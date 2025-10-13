package com.example.OutfitLens.Dto;


import java.util.List;

public record TrendDto(
        Long id,
        String name,
        String description,
        String category,
        String season,
        String imageUrl,
        List<ProductDto> featuredProducts
) {}