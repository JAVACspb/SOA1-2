package com.soa.labwork.repository;

import com.soa.labwork.model.Coordinates;
import com.soa.labwork.model.Discipline;
import com.soa.labwork.model.LabWork;

import jakarta.inject.Singleton;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Singleton  
public class InMemoryLabWorkRepository implements LabWorkRepository {

    private final Map<Integer, LabWork> storage = new ConcurrentHashMap<>();

    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public InMemoryLabWorkRepository() {
    }

    @Override
    public LabWork save(LabWork labWork) {
        
        if (labWork.getId() == null) {
            int newId = idGenerator.getAndIncrement();  
            labWork.setId(newId);
        }
        
        LabWork saved = createCopy(labWork);
        
        storage.put(saved.getId(), saved);
        
        return createCopy(saved);  
    }

    @Override
    public Optional<LabWork> findById(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        
        LabWork labWork = storage.get(id);
        
        return labWork != null ? Optional.of(createCopy(labWork)) : Optional.empty();
    }

    @Override
    public List<LabWork> findAll() {
        
        return storage.values().stream()
                .map(this::createCopy)
                .collect(Collectors.toList());
    }

    @Override
    public LabWork update(LabWork labWork) {
        if (labWork.getId() == null) {
            throw new IllegalArgumentException("ID не может быть null при обновлении");
        }
        
        if (!storage.containsKey(labWork.getId())) {
            throw new IllegalArgumentException("Лабораторная работа с ID " + labWork.getId() + " не найдена");
        }
        
        LabWork updated = createCopy(labWork);
        storage.put(updated.getId(), updated);
        
        return createCopy(updated);  
    }

    @Override
    public boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        
        return storage.remove(id) != null;
    }

    @Override
    public long count() {
        return storage.size();
    }

    @Override
    public boolean existsById(Integer id) {
        if (id == null) {
            return false;
        }
        return storage.containsKey(id);
    }

    private LabWork createCopy(LabWork original) {
        if (original == null) {
            return null;
        }
        
        LabWork copy = new LabWork();
        copy.setId(original.getId());
        copy.setName(original.getName());
        copy.setCreationDate(original.getCreationDate());
        copy.setMinimalPoint(original.getMinimalPoint());
        copy.setDifficulty(original.getDifficulty());
        
        if (original.getCoordinates() != null) {
            Coordinates coordsCopy = new Coordinates(
                original.getCoordinates().getX(),
                original.getCoordinates().getY()
            );
            copy.setCoordinates(coordsCopy);
        }
        
        if (original.getDiscipline() != null) {
            Discipline disciplineCopy = new Discipline();
            disciplineCopy.setName(original.getDiscipline().getName());
            disciplineCopy.setSelfStudyHours(original.getDiscipline().getSelfStudyHours());
            copy.setDiscipline(disciplineCopy);
        }
        
        return copy;
    }
}
