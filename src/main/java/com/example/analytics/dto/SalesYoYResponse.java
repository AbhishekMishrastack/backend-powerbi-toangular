package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SalesYoYResponse {
    private String brand;
    private int currentYear;
    private double currentTotal;
    private int previousYear;
    private double previousTotal;
    private double difference;
    private double growthPercent;
}
