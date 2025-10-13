package com.example.OutfitLens.Dto;

public record StyleProfileDto(
        int minimalism,
        int streetwear,
        int vintage,
        int boho,
        int business,
        String dominantColors,      // "neutral,earth"
        String preferredCategories  // "dresses,jeans"
) {}
