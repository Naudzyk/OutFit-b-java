package com.example.OutfitLens.Dto;

import java.util.List;

public record SimilarityResponse(
        List<Long> productIds,
        Long processingtimeMs
) {
}
