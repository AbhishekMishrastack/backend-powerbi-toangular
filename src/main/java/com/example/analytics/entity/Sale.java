package com.example.analytics.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
public class Sale {
    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Store store;
    private LocalDate date;
    private Integer quantity;
    @Column(name = "sale_value")
    private BigDecimal value;
}