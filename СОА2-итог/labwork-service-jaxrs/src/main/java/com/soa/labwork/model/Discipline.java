package com.soa.labwork.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.io.Serializable;
import java.util.Objects;

@XmlRootElement(name = "discipline")  
@XmlType(name = "discipline")
@XmlAccessorType(XmlAccessType.FIELD)
public class Discipline implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @XmlElement(required = true)  
    @NotBlank(message = "Название дисциплины не может быть null или пустым")
    private String name;

    @XmlElement(nillable = true)  
    @Min(value = 0, message = "Количество часов самостоятельной работы не может быть отрицательным")
    private Long selfStudyHours;

    public Discipline() {
    }

    public Discipline(String name) {
        this.name = name;
    }

    public Discipline(String name, Long selfStudyHours) {
        this.name = name;
        this.selfStudyHours = selfStudyHours;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getSelfStudyHours() {
        return selfStudyHours;
    }

    public void setSelfStudyHours(Long selfStudyHours) {
        this.selfStudyHours = selfStudyHours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Discipline that = (Discipline) o;
        return Objects.equals(name, that.name) && Objects.equals(selfStudyHours, that.selfStudyHours);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, selfStudyHours);
    }

    @Override
    public String toString() {
        return "Discipline{" +
                "name='" + name + '\'' +
                ", selfStudyHours=" + selfStudyHours +
                '}';
    }
}
