package com.example.analytics.service;

import com.example.analytics.dto.DashboardResponse;
import com.example.analytics.dto.MonthlyActiveStores;
import com.example.analytics.dto.SalesMetric;
import com.example.analytics.dto.SalesYoYResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final SalesService salesService;
    private final StoreService storeService;

    public DashboardResponse getOverview(int year, LocalDate from, LocalDate to) {

        List<SalesMetric> salesByBrand = salesService.totalSalesByBrand(from, to);
        List<SalesMetric> salesByCategory = salesService.totalSalesByCategory(from, to);
        List<SalesMetric> salesByRegion = salesService.totalSalesByRegion(from, to);

        List<SalesMetric> topProducts = salesService.topProducts(from, to, 5); // top 5

        List<SalesMetric> activeStoresByRegion = storeService.activeStoresByRegion(from, to);
        List<MonthlyActiveStores> activeStoresByMonth = storeService.activeStoresByMonth(year);

        SalesYoYResponse yoyByBrand = salesService.salesYoYByBrand("Dove", year); // default brand
        SalesYoYResponse yoyByCategory = salesService.salesYoYByCategory("Personal Care", year); // default category

        return new DashboardResponse(
                salesByBrand,
                salesByCategory,
                salesByRegion,
                topProducts,
                activeStoresByRegion,
                activeStoresByMonth,
                yoyByBrand,
                yoyByCategory
        );
    }
}
