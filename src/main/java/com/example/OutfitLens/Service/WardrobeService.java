package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.WardrobeItemDto;
import com.example.OutfitLens.Models.User;

import java.util.List;

public interface WardrobeService {
    WardrobeItemDto addItemToWardrobe(User user, Long productId, String customName, String customImageUrl);
    List<WardrobeItemDto> getUserWardrobe(User user);

}
