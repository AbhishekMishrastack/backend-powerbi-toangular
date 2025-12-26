package com.example.analytics.controller;

import com.example.analytics.dto.DashboardResponse;
import com.example.analytics.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/overview")
    public DashboardResponse overview(
            @RequestParam int year,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ) {
        return dashboardService.getOverview(year, from, to);
    }
}
