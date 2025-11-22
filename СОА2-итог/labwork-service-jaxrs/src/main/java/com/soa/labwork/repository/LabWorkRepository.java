package com.soa.labwork.repository;

import com.soa.labwork.model.LabWork;

import java.util.List;
import java.util.Optional;

public interface LabWorkRepository {

    LabWork save(LabWork labWork);

    Optional<LabWork> findById(Integer id);

    List<LabWork> findAll();

    LabWork update(LabWork labWork);

    boolean deleteById(Integer id);

    long count();

    boolean existsById(Integer id);
}
