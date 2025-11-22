package com.soa.bars.controller;

import com.soa.bars.model.LabWork;
import com.soa.bars.service.BarsService;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  
@RequestMapping(value = "/bars", produces = MediaType.APPLICATION_XML_VALUE)  
public class BarsController {

    private final BarsService barsService;

    public BarsController(BarsService barsService) {
        this.barsService = barsService;
    }

    @DeleteMapping("/discipline/{discipline-id}/labwork/{labwork-id}/remove")
    public ResponseEntity<?> removeLabWorkFromDiscipline(
            @PathVariable("discipline-id") String disciplineId,
            @PathVariable("labwork-id") Integer labWorkId) {
        
        barsService.removeLabWorkFromDiscipline(disciplineId, labWorkId);
        
        return ResponseEntity.ok().build();
    }

    @PostMapping("/discipline/{discipline-id}/make-hardcore")
    public ResponseEntity<MakeHardcoreResponse> makeDisciplineHardcore(
            @PathVariable("discipline-id") String disciplineId) {
        
        List<LabWork> top10Hardest = barsService.makeDisciplineHardcore(disciplineId);
        
        MakeHardcoreResponse response = new MakeHardcoreResponse();
        response.setMessage("10 самых сложных лабораторных работ успешно добавлены в программу дисциплины");
        response.setAddedLabWorks(top10Hardest);
        
        return ResponseEntity.ok(response);
    }

    @XmlRootElement(name = "object")  
    public static class MakeHardcoreResponse {
        
        @XmlElement(required = true)  
        private String message;
        
        @XmlElement(name = "addedLabWorks", required = true)  
        private List<LabWork> addedLabWorks;

        public MakeHardcoreResponse() {
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public List<LabWork> getAddedLabWorks() {
            return addedLabWorks;
        }

        public void setAddedLabWorks(List<LabWork> addedLabWorks) {
            this.addedLabWorks = addedLabWorks;
        }
    }
}
