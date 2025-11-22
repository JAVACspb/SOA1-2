package com.soa.labwork.service;

import com.soa.labwork.model.Difficulty;
import com.soa.labwork.model.LabWork;
import com.soa.labwork.model.LabWorkInput;

import java.time.LocalDate;
import java.util.List;

public interface LabWorkService {

    LabWork createLabWork(LabWorkInput input);

    LabWork getLabWorkById(Integer id);

    LabWork updateLabWork(Integer id, LabWorkInput input);

    void deleteLabWork(Integer id);

    List<LabWork> getAllLabWorks(
            java.util.Map<String, String> filters,
            String sortBy,
            String order,
            int page,
            int size
    );

    double sumMinimalPoints();

    long countByDifficulty(Difficulty difficulty);

    List<com.soa.labwork.model.Discipline> getUniqueDisciplines();
}
