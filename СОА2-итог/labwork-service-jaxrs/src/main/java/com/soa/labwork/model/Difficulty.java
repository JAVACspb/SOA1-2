package com.soa.labwork.model;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "difficulty")  
@XmlEnum                        
public enum Difficulty {
    
    VERY_EASY,
    
    EASY,
    
    TERRIBLE
}
