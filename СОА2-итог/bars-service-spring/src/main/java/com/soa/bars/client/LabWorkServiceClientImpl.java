package com.soa.bars.client;

import com.soa.bars.model.LabWork;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component  
public class LabWorkServiceClientImpl implements LabWorkServiceClient {

    private final String labWorkServiceUrl;

    private final RestTemplate restTemplate;

    public LabWorkServiceClientImpl(
            @Value("${labwork.service.url:http://localhost:8080/api}") String labWorkServiceUrl,
            RestTemplate restTemplate) {
        this.labWorkServiceUrl = labWorkServiceUrl;
        this.restTemplate = restTemplate;
    }

    @Override
    public List<LabWork> getAllLabWorks() {
        try {
            
            String url = labWorkServiceUrl + "/labworks";
            
            LabWork[] labWorks = restTemplate.getForObject(url, LabWork[].class);
            
            return labWorks != null ? Arrays.asList(labWorks) : List.of();
        } catch (RestClientException e) {
            
            throw new RestClientException("Ошибка при получении списка лабораторных работ: " + e.getMessage(), e);
        }
    }

    @Override
    public LabWork getLabWorkById(Integer id) {
        try {
            
            String url = labWorkServiceUrl + "/labworks/" + id;
            
            return restTemplate.getForObject(url, LabWork.class);
        } catch (RestClientException e) {
            
            throw new RestClientException("Ошибка при получении лабораторной работы с ID " + id + ": " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteLabWork(Integer id) {
        try {
            
            String url = labWorkServiceUrl + "/labworks/" + id;
            
            restTemplate.delete(url);
        } catch (RestClientException e) {
            
            throw new RestClientException("Ошибка при удалении лабораторной работы с ID " + id + ": " + e.getMessage(), e);
        }
    }
}
