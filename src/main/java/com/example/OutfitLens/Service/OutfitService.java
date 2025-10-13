package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.OutfitDto;
import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Models.User;

import java.util.List;

public interface OutfitService {
    OutfitDto createOutfit(User user, String name, String occasion, String season, List<Long> wardrobeItemIds);
    List<OutfitDto> getUserOutfits(User user);
    List<ProductDto> getRecommendationsForOutfit(Long outfitId);
    OutfitDto generateOutfitIdea(User user, String occasion, String season);
}
