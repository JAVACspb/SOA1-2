package com.soa.labwork.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@XmlRootElement(name = "labWork")  
@XmlType(name = "labWork")         
@XmlAccessorType(XmlAccessType.FIELD)  
public class LabWork implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @XmlElement(required = true)  
    @Min(value = 1, message = "ID должен быть больше 0")
    private Integer id;

    @XmlElement(required = true)
    @NotBlank(message = "Название не может быть null или пустым")
    private String name;

    @XmlElement(required = true)
    @NotNull(message = "Координаты не могут быть null")
    @Valid  
    private Coordinates coordinates;

    @XmlElement(required = true)
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    @NotNull(message = "Дата создания не может быть null")
    private LocalDate creationDate;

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

    public LabWork() {
    }

    public LabWork(String name, Coordinates coordinates, Double minimalPoint, 
                   Difficulty difficulty, Discipline discipline) {
        this.name = name;
        this.coordinates = coordinates;
        this.minimalPoint = minimalPoint;
        this.difficulty = difficulty;
        this.discipline = discipline;
    }

    public LabWork(Integer id, String name, Coordinates coordinates, LocalDate creationDate,
                   Double minimalPoint, Difficulty difficulty, Discipline discipline) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.minimalPoint = minimalPoint;
        this.difficulty = difficulty;
        this.discipline = discipline;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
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

    @Override
    public boolean equals(Object o) {
        
        if (this == o) return true;
        
        if (o == null || getClass() != o.getClass()) return false;
        
        LabWork labWork = (LabWork) o;
        return Objects.equals(id, labWork.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "LabWork{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", minimalPoint=" + minimalPoint +
                ", difficulty=" + difficulty +
                ", discipline=" + discipline +
                '}';
    }
}
