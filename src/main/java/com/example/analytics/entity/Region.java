package com.example.analytics.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Region {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
}