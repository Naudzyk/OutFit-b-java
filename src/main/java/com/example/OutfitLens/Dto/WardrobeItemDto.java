package com.example.OutfitLens.Dto;

public record WardrobeItemDto(
        Long id,
        ProductDto product,          // null, если пользовательская вещь
        String customName,           // заполняется, если product == null
        String customImageUrl,
        String category,
        String color
) {}
