package com.example.OutfitLens.Dto;

import java.math.BigDecimal;

public record ProductDto(
        Long id,
        String name,
        String brand,
        String category,
        String subcategory,
        BigDecimal price,
        String currency,
        String imageUrl,
        String productUrl,
        String retailer
) {}
