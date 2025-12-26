package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ActiveStoresYoY {
    private int currentYear;
    private Long currentYearStores;
    private int previousYear;
    private Long previousYearStores;
    private Double growthPercentage;   // null if previous = 0
}
