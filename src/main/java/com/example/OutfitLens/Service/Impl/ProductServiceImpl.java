package com.example.OutfitLens.Service.Impl;

import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Models.Product;
import com.example.OutfitLens.Repository.ProductRepository;
import com.example.OutfitLens.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Transactional
    @Override
    public List<ProductDto> findProducts(String category, String brand, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));
        return toDto(product);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ProductDto> findBudgetAlternatives(Long productId, BigDecimal maxPrice) {
        Product original = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Исходный товар не найден"));
        return productRepository.findBudgetAlternatives(
                        original.getCategory(),
                        maxPrice,
                        productId
                ).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private ProductDto toDto(Product product) {
        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getBrand(),
                product.getCategory(),
                product.getSubcategory(),
                product.getPrice(),
                product.getCurrency(),
                product.getImageUrl(),
                product.getProductUrl(),
                product.getRetailer()
        );
    }
}
