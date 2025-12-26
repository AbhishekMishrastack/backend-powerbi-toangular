package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class YoYCategoryMetric {
    private String category;
    private Double currentYear;
    private Double previousYear;
    private Double growthPercentage; // null means cannot calculate
}
