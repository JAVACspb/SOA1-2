package com.soa.bars.service;

import com.soa.bars.model.LabWork;

import java.util.List;

public interface BarsService {

    void removeLabWorkFromDiscipline(String disciplineId, Integer labWorkId);

    List<LabWork> makeDisciplineHardcore(String disciplineId);
}
