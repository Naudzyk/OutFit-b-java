package com.example.OutfitLens.Dto;


public record StyleQuestionDto(
        Long id,
        String type,                // "outfit" или "item"
        String optionAImageUrl,
        String optionBImageUrl,
        String optionALabel,
        String optionBLabel
) {}
