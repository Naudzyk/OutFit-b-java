package com.example.OutfitLens.Dto;


import java.util.List;

public record OutfitDto(
        Long id,
        String name,
        String occasion,
        String season,
        List<WardrobeItemDto> items,
        List<ProductDto> recommendations // недостающие элементы
) {}
