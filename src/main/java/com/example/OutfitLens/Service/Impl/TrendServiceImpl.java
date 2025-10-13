package com.example.OutfitLens.Service.Impl;

import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Dto.TrendDto;
import com.example.OutfitLens.Models.Product;
import com.example.OutfitLens.Models.Trend;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Repository.TrendRepository;
import com.example.OutfitLens.Service.ProductService;
import com.example.OutfitLens.Service.StyleProfileService;
import com.example.OutfitLens.Service.TrendService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TrendServiceImpl implements TrendService {

    private final TrendRepository trendRepository;
    private final ProductService productService;
    private final StyleProfileService styleProfileService;

    @Transactional(readOnly = true)
    public List<TrendDto> getPersonalizedTrends(User user) {
        // 1. Получаем активные тренды
        List<Trend> activeTrends = trendRepository.findByValidUntilAfterAndIsActiveTrue(LocalDateTime.now());

        // 2. Получаем стилевой профиль пользователя
        // StyleProfileDto profile = styleProfileService.getUserStyleProfile(user);

        // 3. Фильтруем по стилю (в реальности — сложная логика)
        // Пока возвращаем все активные тренды

        return activeTrends.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private TrendDto toDto(Trend trend) {
        List<ProductDto> featured = trend.getFeaturedProducts().stream()
                .map(this::toProductDto)
                .collect(Collectors.toList());

        return new TrendDto(
                trend.getId(),
                trend.getName(),
                trend.getDescription(),
                trend.getCategory(),
                trend.getSeason().name(),
                trend.getImageUrl(),
                featured
        );
    }

    private ProductDto toProductDto(Product product) {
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
