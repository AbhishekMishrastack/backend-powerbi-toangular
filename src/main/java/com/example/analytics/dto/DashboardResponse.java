package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private List<SalesMetric> salesByBrand;
    private List<SalesMetric> salesByCategory;
    private List<SalesMetric> salesByRegion;
    private List<SalesMetric> topProducts;

    private List<SalesMetric> activeStoresByRegion;
    private List<MonthlyActiveStores> activeStoresByMonth;

    private SalesYoYResponse yoyByBrand;
    private SalesYoYResponse yoyByCategory;
}
