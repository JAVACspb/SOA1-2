package com.soa.bars.service;

import com.soa.bars.client.LabWorkServiceClient;
import com.soa.bars.model.LabWork;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service  
public class BarsServiceImpl implements BarsService {

    private final LabWorkServiceClient labWorkServiceClient;

    public BarsServiceImpl(LabWorkServiceClient labWorkServiceClient) {
        this.labWorkServiceClient = labWorkServiceClient;
    }

    @Override
    public void removeLabWorkFromDiscipline(String disciplineId, Integer labWorkId) {
        
        labWorkServiceClient.deleteLabWork(labWorkId);
    }

    @Override
    public List<LabWork> makeDisciplineHardcore(String disciplineId) {
        
        List<LabWork> allLabWorks = labWorkServiceClient.getAllLabWorks();
        
        Comparator<LabWork> difficultyComparator = Comparator
                .comparing((LabWork lw) -> lw.getDifficulty() != null ? lw.getDifficulty().ordinal() : -1)
                .reversed()  
                .thenComparing((LabWork lw) -> lw.getMinimalPoint() != null ? lw.getMinimalPoint() : 0.0)
                .reversed();  
        
        List<LabWork> top10Hardest = allLabWorks.stream()
                .sorted(difficultyComparator)
                .limit(10)
                .collect(Collectors.toList());
        
        return top10Hardest;
    }
}
