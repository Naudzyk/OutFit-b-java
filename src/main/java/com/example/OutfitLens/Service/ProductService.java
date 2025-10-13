package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.ProductDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    List<ProductDto> findProducts(String category, String brand, BigDecimal minPrice, BigDecimal maxPrice);

    List<ProductDto> findBudgetAlternatives(Long productId, BigDecimal maxPrice);


}
