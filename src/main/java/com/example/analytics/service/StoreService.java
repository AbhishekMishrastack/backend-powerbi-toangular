package com.example.analytics.service;

import com.example.analytics.dto.MonthlyActiveStores;
import com.example.analytics.dto.SalesMetric;
import com.example.analytics.repository.SaleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final SaleRepo saleRepo;

    public Long activeStoresByYear(int year) {
        Long count = saleRepo.activeStoreYear(year);
        return count == null ? 0L : count;
    }

    public Long activeStoreCountByBrand(String brand, LocalDate from, LocalDate to) {
        Long count = saleRepo.activeStoreCountByBrand(brand, from, to);
        return count == null ? 0L : count;
    }

    public List<MonthlyActiveStores> activeStoresByMonth(int year) {
        List<Object[]> results = saleRepo.activeStoreCountByMonth(year);

        return results.stream().map(r -> {
            int monthNum = ((Number) r[0]).intValue();
            Long count = ((Number) r[1]).longValue();

            // convert numeric month -> full English month name
            String monthName = Month.of(monthNum)
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            return new MonthlyActiveStores(monthName, count);
        }).toList();
    }

    public List<SalesMetric> activeStoresByRegion(LocalDate from, LocalDate to) {
        List<Object[]> results = saleRepo.activeStoreCountByRegion(from, to);

        return results.stream()
                .map(r -> new SalesMetric(
                        r[0].toString(),                   // region name
                        ((Number) r[1]).doubleValue()      // store count as value
                ))
                .toList();
    }
}
