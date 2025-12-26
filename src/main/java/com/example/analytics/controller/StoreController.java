package com.example.analytics.controller;

import com.example.analytics.dto.ActiveStoresByRegion;
import com.example.analytics.dto.ActiveStoresYoY;
import com.example.analytics.dto.MonthlyActiveStores;
import com.example.analytics.dto.SalesMetric;
import com.example.analytics.service.SalesService;
import com.example.analytics.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/stores")
public class StoreController {
    private final SalesService service;
    @Autowired
    StoreService storeService;

    public StoreController(SalesService s) {
        this.service = s;
    }

    @GetMapping("/active-count")
    public Long activeCount(@RequestParam String from, @RequestParam String to) {
        return service.activeStoreCount(LocalDate.parse(from), LocalDate.parse(to));
    }

    @GetMapping("/active-yoy")
    public Long activeYear(@RequestParam int year) {
        return service.activeStoreYear(year);
    }
    @GetMapping("/active-count/year")
    public Long activeStoresByYear(@RequestParam int year) {
        return storeService.activeStoresByYear(year);
    }

    @GetMapping("/active-count/brand")
    public Long activeStoreCountByBrand(
            @RequestParam String brand,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ){
        return storeService.activeStoreCountByBrand(brand, from, to);
    }


    @GetMapping("/active-count/month")
    public List<MonthlyActiveStores> activeStoresByMonth(@RequestParam int year) {
        return storeService.activeStoresByMonth(year);
    }

    @GetMapping("/active/monthly")
    public List<MonthlyActiveStores> activeStoresMonthly(
            @RequestParam int year
    ) {
        return service.activeStoresByMonth(year);
    }

    @GetMapping("/active/yoy")
    public ActiveStoresYoY activeStoresYoY(
            @RequestParam int year
    ){
        return service.activeStoresYoY(year);
    }



    @GetMapping("/active/region")
    public List<SalesMetric> activeStoresByRegion(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ){
        return storeService.activeStoresByRegion(from, to);
    }
}