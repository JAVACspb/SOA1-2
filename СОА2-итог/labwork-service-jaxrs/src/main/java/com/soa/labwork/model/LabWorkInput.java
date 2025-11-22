package com.soa.labwork.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.io.Serializable;

@XmlRootElement(name = "labWork")  
@XmlType(name = "labWork")
@XmlAccessorType(XmlAccessType.FIELD)
public class LabWorkInput implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @XmlElement(required = true)
    @NotBlank(message = "Название не может быть null или пустым")
    private String name;

    @XmlElement(required = true)
    @NotNull(message = "Координаты не могут быть null")
    @Valid  
    private Coordinates coordinates;

    @XmlElement(required = true)
    @NotNull(message = "Минимальный балл не может быть null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Минимальный балл должен быть больше 0")
    private Double minimalPoint;

    @XmlElement(required = true)
    @NotNull(message = "Сложность не может быть null")
    private Difficulty difficulty;

    @XmlElement(nillable = true)  
    @Valid  
    private Discipline discipline;

    public LabWorkInput() {
    }

    public LabWorkInput(String name, Coordinates coordinates, Double minimalPoint,
                        Difficulty difficulty, Discipline discipline) {
        this.name = name;
        this.coordinates = coordinates;
        this.minimalPoint = minimalPoint;
        this.difficulty = difficulty;
        this.discipline = discipline;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public Double getMinimalPoint() {
        return minimalPoint;
    }

    public void setMinimalPoint(Double minimalPoint) {
        this.minimalPoint = minimalPoint;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public void setDiscipline(Discipline discipline) {
        this.discipline = discipline;
    }

    public LabWork toLabWork() {
        LabWork labWork = new LabWork();
        labWork.setName(this.name);
        labWork.setCoordinates(this.coordinates);
        labWork.setMinimalPoint(this.minimalPoint);
        labWork.setDifficulty(this.difficulty);
        labWork.setDiscipline(this.discipline);
        
        return labWork;
    }
}
