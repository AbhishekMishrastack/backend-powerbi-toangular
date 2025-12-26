package com.example.analytics.entity;
import jakarta.persistence.*;import lombok.Data;
@Entity @Data public class Store{
 @Id @GeneratedValue private Long id;
 private String name;
 @ManyToOne private Region region;
}