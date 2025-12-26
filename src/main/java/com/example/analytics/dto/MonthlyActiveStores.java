package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MonthlyActiveStores {
    private String month;
    private Long activeStores;
}
