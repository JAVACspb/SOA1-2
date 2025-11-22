package com.soa.labwork.service;

import com.soa.labwork.model.Difficulty;
import com.soa.labwork.model.Discipline;
import com.soa.labwork.model.LabWork;
import com.soa.labwork.model.LabWorkInput;
import com.soa.labwork.repository.LabWorkRepository;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.ws.rs.NotFoundException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Singleton  
public class LabWorkServiceImpl implements LabWorkService {

    private final LabWorkRepository repository;

    @Inject  
    public LabWorkServiceImpl(LabWorkRepository repository) {
        this.repository = repository;
    }

    @Override
    public LabWork createLabWork(LabWorkInput input) {
        
        LabWork labWork = input.toLabWork();
        
        labWork.setCreationDate(LocalDate.now());
        
        return repository.save(labWork);
    }

    @Override
    public LabWork getLabWorkById(Integer id) {
        
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Лабораторная работа с ID " + id + " не найдена"));
    }

    @Override
    public LabWork updateLabWork(Integer id, LabWorkInput input) {
        
        LabWork existing = getLabWorkById(id);
        
        LabWork updated = input.toLabWork();
        updated.setId(id);  
        updated.setCreationDate(existing.getCreationDate());  
        
        return repository.update(updated);
    }

    @Override
    public void deleteLabWork(Integer id) {
        
        getLabWorkById(id);
        
        repository.deleteById(id);
    }

    @Override
    public List<LabWork> getAllLabWorks(
            Map<String, String> filters,
            String sortBy,
            String order,
            int page,
            int size) {
        
        Stream<LabWork> stream = repository.findAll().stream();
        
        if (filters != null && !filters.isEmpty()) {
            stream = stream.filter(labWork -> matchesFilters(labWork, filters));
        }
        
        if (sortBy != null && !sortBy.trim().isEmpty()) {
            Comparator<LabWork> comparator = getComparator(sortBy);
            if ("desc".equalsIgnoreCase(order)) {
                comparator = comparator.reversed();  
            }
            stream = stream.sorted(comparator);
        }
        
        int skip = (page - 1) * size;
        List<LabWork> result = stream
                .skip(skip)
                .limit(size)
                .collect(Collectors.toList());
        
        return result;
    }

    private boolean matchesFilters(LabWork labWork, Map<String, String> filters) {
        for (Map.Entry<String, String> entry : filters.entrySet()) {
            String fieldName = entry.getKey();
            String expectedValue = entry.getValue();
            
            if (expectedValue == null || expectedValue.trim().isEmpty()) {
                continue;  
            }
            
            Object fieldValue = getFieldValue(labWork, fieldName);
            
            String fieldValueStr = fieldValue != null ? fieldValue.toString() : null;
            
            if (!expectedValue.equalsIgnoreCase(fieldValueStr != null ? fieldValueStr : "")) {
                return false;  
            }
        }
        
        return true;  
    }

    private Object getFieldValue(LabWork labWork, String fieldName) {
        if (fieldName == null || fieldName.trim().isEmpty()) {
            return null;
        }
        
        String[] parts = fieldName.split("\\.");
        
        try {
            Object value = labWork;
            
            for (String part : parts) {
                if (value == null) {
                    return null;
                }
                
                value = getFieldValueByPart(value, part);
            }
            
            return value;
        } catch (Exception e) {
            return null;  
        }
    }

    private Object getFieldValueByPart(Object obj, String fieldName) {
        if (obj == null) {
            return null;
        }
        
        if (obj instanceof LabWork) {
            LabWork lw = (LabWork) obj;
            switch (fieldName.toLowerCase()) {
                case "id": return lw.getId();
                case "name": return lw.getName();
                case "minimalpoint": return lw.getMinimalPoint();
                case "difficulty": return lw.getDifficulty();
                case "creationdate": return lw.getCreationDate();
                case "coordinates": return lw.getCoordinates();
                case "discipline": return lw.getDiscipline();
            }
        }
        
        if (obj instanceof Discipline) {
            Discipline d = (Discipline) obj;
            switch (fieldName.toLowerCase()) {
                case "name": return d.getName();
                case "selfstudyhours": return d.getSelfStudyHours();
            }
        }
        
        if (obj instanceof com.soa.labwork.model.Coordinates) {
            com.soa.labwork.model.Coordinates c = (com.soa.labwork.model.Coordinates) obj;
            switch (fieldName.toLowerCase()) {
                case "x": return c.getX();
                case "y": return c.getY();
            }
        }
        
        return null;
    }

    private Comparator<LabWork> getComparator(String sortBy) {
        if (sortBy == null || sortBy.trim().isEmpty()) {
            return Comparator.comparing(LabWork::getId);  
        }
        
        String field = sortBy.toLowerCase().trim();
        
        switch (field) {
            case "id":
                return Comparator.comparing(LabWork::getId, Comparator.nullsLast(Comparator.naturalOrder()));
            case "name":
                return Comparator.comparing(LabWork::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "minimalpoint":
                return Comparator.comparing(LabWork::getMinimalPoint, Comparator.nullsLast(Comparator.naturalOrder()));
            case "difficulty":
                
                return Comparator.comparing(LabWork::getDifficulty, Comparator.nullsLast(
                    Comparator.comparing(d -> d == null ? -1 : d.ordinal())
                ));
            case "creationdate":
                return Comparator.comparing(LabWork::getCreationDate, Comparator.nullsLast(Comparator.naturalOrder()));
            
            case "discipline.name":
                return Comparator.comparing(
                    lw -> lw.getDiscipline() != null ? lw.getDiscipline().getName() : null,
                    Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                );
            case "coordinates.x":
                return Comparator.comparing(
                    lw -> lw.getCoordinates() != null ? lw.getCoordinates().getX() : null,
                    Comparator.nullsLast(Comparator.naturalOrder())
                );
            case "coordinates.y":
                return Comparator.comparing(
                    lw -> lw.getCoordinates() != null ? lw.getCoordinates().getY() : null,
                    Comparator.nullsLast(Comparator.naturalOrder())
                );
        }
        
        return Comparator.comparing(LabWork::getId, Comparator.nullsLast(Comparator.naturalOrder()));
    }

    @Override
    public double sumMinimalPoints() {
        return repository.findAll().stream()
                .mapToDouble(lw -> lw.getMinimalPoint() != null ? lw.getMinimalPoint() : 0.0)
                .sum();
    }

    @Override
    public long countByDifficulty(Difficulty difficulty) {
        if (difficulty == null) {
            return 0;
        }
        
        int difficultyOrdinal = difficulty.ordinal();
        
        return repository.findAll().stream()
                .filter(lw -> lw.getDifficulty() != null)
                .filter(lw -> lw.getDifficulty().ordinal() < difficultyOrdinal)
                .count();
    }

    @Override
    public List<Discipline> getUniqueDisciplines() {
        
        Map<String, Discipline> uniqueDisciplines = new LinkedHashMap<>();
        
        for (LabWork labWork : repository.findAll()) {
            Discipline discipline = labWork.getDiscipline();
            if (discipline != null && discipline.getName() != null) {
                
                uniqueDisciplines.putIfAbsent(discipline.getName(), discipline);
            }
        }
        
        return new ArrayList<>(uniqueDisciplines.values());
    }
}
