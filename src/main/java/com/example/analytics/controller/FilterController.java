package com.example.analytics.controller;

import com.example.analytics.repository.SaleRepo;
import com.example.analytics.entity.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/filters")
public class FilterController {
    private final SaleRepo repo;

    public FilterController(SaleRepo r) {
        this.repo = r;
    }

    @GetMapping("/brands")
    public List<String> brands() {
        System.out.println(repo.findAll().stream().map(s -> s.getProduct().getBrand()).distinct().toList());
        return repo.findAll().stream().map(s -> s.getProduct().getBrand()).distinct().toList();
    }

    @GetMapping("/products")
    public List<String> products() {
        System.out.println(repo.findAll().stream().map(s -> s.getStore().getRegion().getName()).distinct().toList());
        return repo.findAll().stream().map(s -> s.getProduct().getName()).distinct().toList();
    }

    @GetMapping("/regions")
    public List<String> regions() {
        System.out.println(repo.findAll().stream().map(s -> s.getStore().getRegion().getName()).distinct().toList());
        return repo.findAll().stream().map(s -> s.getStore().getRegion().getName()).distinct().toList();
    }

    @GetMapping("/categories")
    public List<String> categories() {
        System.out.println(repo.findAll().stream().map(s -> s.getProduct().getCategory()).distinct().toList());
        return repo.findAll().stream().map(s -> s.getProduct().getCategory()).distinct().toList();
    }
}