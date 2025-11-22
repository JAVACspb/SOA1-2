package com.soa.labwork.resource;

import com.soa.labwork.model.Difficulty;
import com.soa.labwork.model.Discipline;
import com.soa.labwork.service.LabWorkService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@Path("/labworks")  
@Produces(MediaType.APPLICATION_XML)
public class SpecialOperationsResource {

    private final LabWorkService labWorkService;

    @Inject
    public SpecialOperationsResource(LabWorkService labWorkService) {
        this.labWorkService = labWorkService;
    }

    @GET
    @Path("/sum/minimal-point")
    public SumResponse sumMinimalPoints() {
        
        double sum = labWorkService.sumMinimalPoints();
        
        return new SumResponse(sum);
    }

    @GET
    @Path("/count/difficulty/{difficulty}")
    public CountResponse countByDifficulty(@PathParam("difficulty") String difficulty) {
        
        Difficulty difficultyEnum;
        try {
            difficultyEnum = Difficulty.valueOf(difficulty.toUpperCase());
        } catch (IllegalArgumentException e) {
            
            throw new BadRequestException("Некорректный уровень сложности: " + difficulty);
        }
        
        long count = labWorkService.countByDifficulty(difficultyEnum);
        
        return new CountResponse(count);
    }

    @GET
    @Path("/unique/disciplines")
    public List<Discipline> getUniqueDisciplines() {
        
        return labWorkService.getUniqueDisciplines();
    }

    @XmlRootElement(name = "object")  
    public static class SumResponse {
        
        @XmlElement(required = true)  
        private Double sum;

        public SumResponse() {
        }

        public SumResponse(double sum) {
            this.sum = sum;
        }

        public Double getSum() {
            return sum;
        }

        public void setSum(Double sum) {
            this.sum = sum;
        }
    }

    @XmlRootElement(name = "object")  
    public static class CountResponse {
        
        @XmlElement(required = true)  
        private Long count;

        public CountResponse() {
        }

        public CountResponse(long count) {
            this.count = count;
        }

        public Long getCount() {
            return count;
        }

        public void setCount(Long count) {
            this.count = count;
        }
    }
}
