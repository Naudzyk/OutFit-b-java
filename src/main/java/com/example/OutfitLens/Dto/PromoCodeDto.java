package com.example.OutfitLens.Dto;

import java.time.LocalDateTime;

public record PromoCodeDto(
        String code,
        String retailer,
        String description,
        LocalDateTime validUntil
) {}