package com.example.analytics.dto;

import java.math.BigDecimal;

public record SalesYoYDTO(BigDecimal currentYear, BigDecimal previousYear, double growthPercentage) {
}