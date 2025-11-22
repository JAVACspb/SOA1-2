package com.soa.bars.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.io.Serializable;

@XmlRootElement(name = "discipline")
@XmlType(name = "discipline")
@XmlAccessorType(XmlAccessType.FIELD)
public class Discipline implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @XmlElement
    private String name;

    @XmlElement(nillable = true)
    private Long selfStudyHours;

    public Discipline() {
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
}
