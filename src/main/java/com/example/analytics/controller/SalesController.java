package com.example.analytics.controller;

import com.example.analytics.dto.*;
import com.example.analytics.service.SalesService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesController {
    private final SalesService service;

    public SalesController(SalesService s) {
        this.service = s;
    }

    @GetMapping("/total-by-brand")
    public List<SalesMetricDTO> totalByBrand(@RequestParam String from, @RequestParam String to) {
        return service.totalByBrand(LocalDate.parse(from), LocalDate.parse(to));
    }

    @GetMapping("/total-by-product")
    public List<SalesMetricDTO> totalByProduct(@RequestParam String from, @RequestParam String to) {
        // reuse totalByBrand logic switching to product key later if needed
        return service.totalByProduct(LocalDate.parse(from), LocalDate.parse(to));
    }

    @GetMapping("/yoy")
    public SalesYoYDTO yoy(@RequestParam String brand, @RequestParam int year) {
        return service.yoyForBrand(brand, year);
    }

    @GetMapping("/top-products")
    public List<SalesMetric> topProducts(@RequestParam String from, @RequestParam String to, @RequestParam int limit) {
        return service.topProducts(LocalDate.parse(from), LocalDate.parse(to), limit);
    }

    @GetMapping("/yoy-brand")
    public SalesYoYResponse yoySalesByBrand(
            @RequestParam String brand,
            @RequestParam int currentYear
    ) {
        return service.salesYoYByBrand(brand, currentYear);
    }

    @GetMapping("/total-by-region")
    public List<SalesMetric> totalSalesByRegion(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ){
        return service.totalSalesByRegion(from, to);
    }

    @GetMapping("/total-by-category")
    public List<SalesMetric> totalSalesByCategory(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ){
        return service.totalSalesByCategory(from, to);
    }

    @GetMapping("/yoy-category")
    public List<YoYCategoryMetric> yoyCategory(@RequestParam int year) {
        return service.yoySalesByCategory(year);
    }

    @GetMapping("/yoy-category-detail")
    public SalesYoYResponse yoySalesByCategoryDetail(
            @RequestParam String category,
            @RequestParam int currentYear
    ) {
        return service.salesYoYByCategory(category, currentYear);
    }

}