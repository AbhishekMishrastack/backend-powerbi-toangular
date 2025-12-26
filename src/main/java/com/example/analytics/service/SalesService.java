package com.example.analytics.service;

import com.example.analytics.dto.*;
import com.example.analytics.repository.SaleRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SalesService {
    private final SaleRepo repo;

    public SalesService(SaleRepo r) {
        this.repo = r;
    }

    public List<SalesMetricDTO> totalByBrand(LocalDate from, LocalDate to) {
        return repo.totalSalesByBrand(from, to).stream()
                .map(o -> new SalesMetricDTO((String) o[0], (java.math.BigDecimal) o[1])).toList();
    }

    public List<SalesMetricDTO> totalByProduct(LocalDate from, LocalDate to) {
        return repo.totalSalesByProduct(from, to).stream()
                .map(o -> new SalesMetricDTO((String) o[0], (java.math.BigDecimal) o[1])).toList();
    }

    public SalesYoYDTO yoyForBrand(String brand, int year) {
        var current = repo.yearTotalsByBrand(year).stream().filter(o -> o[0].equals(brand)).findFirst().map(o -> (java.math.BigDecimal) o[1]).orElse(java.math.BigDecimal.ZERO);
        var prev = repo.yearTotalsByBrand(year - 1).stream().filter(o -> o[0].equals(brand)).findFirst().map(o -> (java.math.BigDecimal) o[1]).orElse(java.math.BigDecimal.ZERO);
        double growth = prev.compareTo(java.math.BigDecimal.ZERO) == 0 ? 100 : current.subtract(prev).doubleValue() / prev.doubleValue() * 100;
        return new SalesYoYDTO(current, prev, growth);
    }

    public List<SalesMetric> topProducts(LocalDate from, LocalDate to, int limit) {
        return repo.topProducts(from, to, limit).stream()
                .map(r -> new SalesMetric(
                        r[0].toString(),                    // product name
                        ((Number) r[1]).doubleValue()       // total value
                ))
                .toList();
    }

    public Long activeStoreCount(LocalDate from, LocalDate to) {
        return repo.activeStoreCount(from, to);
    }

    public Long activeStoreYear(int year) {
        return repo.activeStoreYear(year);
    }

    public SalesYoYResponse salesYoYByBrand(String brand, int currentYear) {
        int previousYear = currentYear - 1;

        Double currentTotal = repo.yearTotalByBrandAndBrandName(brand, currentYear);
        Double prevTotal = repo.yearTotalByBrandAndBrandName(brand, previousYear);

        currentTotal = currentTotal == null ? 0.0 : currentTotal;
        prevTotal = prevTotal == null ? 0.0 : prevTotal;

        double diff = currentTotal - prevTotal;
        double growth = prevTotal == 0 ? 100.0 : (diff / prevTotal) * 100;

        return new SalesYoYResponse(
                brand,
                currentYear,
                currentTotal,
                previousYear,
                prevTotal,
                diff,
                growth
        );
    }

    public List<SalesMetric> totalSalesByRegion(LocalDate from, LocalDate to) {
        return repo.totalSalesByRegion(from, to)
                .stream()
                .map(r -> {
                    String region = r[0].toString();
                    Double total = ((Number) r[1]).doubleValue();  // <-- FIX
                    return new SalesMetric(region, total);
                })
                .toList();
    }


    public List<SalesMetric> totalSalesByCategory(LocalDate from, LocalDate to) {
        return repo.totalSalesByCategory(from, to)
                .stream()
                .map(r -> {
                    String category = r[0].toString();
                    Double total = ((Number) r[1]).doubleValue(); // <-- FIX
                    return new SalesMetric(category, total);
                })
                .toList();
    }

    public List<MonthlyActiveStores> activeStoresByMonth(int year) {
        List<Object[]> results = repo.activeStoreCountByMonth(year);

        return results.stream().map(r -> {
            int monthNum = ((Number) r[0]).intValue();
            Long count = ((Number) r[1]).longValue();


            String monthName = Month.of(monthNum).getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            return new MonthlyActiveStores(monthName, count);
        }).toList();
    }


    public SalesYoYResponse salesYoYByCategory(String category, int currentYear) {
        int previousYear = currentYear - 1;

        Double current = repo.yearTotalByCategory(category, currentYear);
        Double prev = repo.yearTotalByCategory(category, previousYear);

        current = current == null ? 0.0 : current;
        prev = prev == null ? 0.0 : prev;

        double diff = current - prev;
        double growth = prev == 0 ? 100.0 : (diff / prev) * 100; // prevent division by zero

        return new SalesYoYResponse(
                category,
                currentYear,
                current,
                previousYear,
                prev,
                diff,
                growth
        );
    }

    public List<SalesMetric> totalSalesByBrand(LocalDate from, LocalDate to) {
        return repo.totalSalesByBrand(from, to).stream()
                .map(r -> new SalesMetric(
                        r[0].toString(),                    // brand
                        ((Number) r[1]).doubleValue()       // total sales
                ))
                .toList();
    }


    public List<YoYCategoryMetric> yoySalesByCategory(int year) {
        int prev = year - 1;

        List<Object[]> curr = repo.totalsByCategoryYear(year);
        List<Object[]> last = repo.totalsByCategoryYear(prev);

        // Convert lists to map for quick lookup
        Map<String, Double> currMap = curr.stream()
                .collect(Collectors.toMap(
                        r -> r[0].toString(),
                        r -> ((Number) r[1]).doubleValue()
                ));

        Map<String, Double> lastMap = last.stream()
                .collect(Collectors.toMap(
                        r -> r[0].toString(),
                        r -> ((Number) r[1]).doubleValue()
                ));

        // Merge categories from both years
        Set<String> allCategories = new HashSet<>();
        allCategories.addAll(currMap.keySet());
        allCategories.addAll(lastMap.keySet());

        return allCategories.stream()
                .map(cat -> {
                    Double current = currMap.getOrDefault(cat, 0.0);
                    Double previous = lastMap.getOrDefault(cat, 0.0);
                    Double growth = previous == 0 ? null :
                            ((current - previous) / previous) * 100.0;

                    return new YoYCategoryMetric(cat, current, previous, growth);
                })
                .toList();
    }


    public ActiveStoresYoY activeStoresYoY(int year) {
        int prevYear = year - 1;

        Long current = repo.activeStoreCountByYear(year);
        Long previous = repo.activeStoreCountByYear(prevYear);

        // calculate growth safely
        Double growth = (previous == null || previous == 0)
                ? null
                : ((current - previous) / (double) previous) * 100.0;

        return new ActiveStoresYoY(year, current, prevYear, previous, growth);
    }





}