package com.example.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ActiveStoresByRegion {
    private String region;
    private Long activeStores;
}
