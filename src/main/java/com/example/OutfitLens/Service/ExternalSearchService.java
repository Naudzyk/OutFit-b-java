package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.ProductDto;

import java.util.List;

public interface ExternalSearchService {
    List<ProductDto> searchByImage(byte[] imageBytes);
}
