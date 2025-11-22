package com.soa.bars.client;

import com.soa.bars.model.LabWork;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

public interface LabWorkServiceClient {

    List<LabWork> getAllLabWorks();

    LabWork getLabWorkById(Integer id);

    void deleteLabWork(Integer id);
}
