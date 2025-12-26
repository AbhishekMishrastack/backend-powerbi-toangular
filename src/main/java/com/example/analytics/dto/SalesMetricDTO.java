package com.example.analytics.dto;

import java.math.BigDecimal;

public record SalesMetricDTO(String key,      // example: brand name or product name
                             BigDecimal total) {
}
