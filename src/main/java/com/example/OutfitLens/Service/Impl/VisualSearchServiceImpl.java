package com.example.OutfitLens.Service.Impl;


import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Dto.SimilarityResponse;
import com.example.OutfitLens.Exception.AiServiceException;
import com.example.OutfitLens.Models.Product;
import com.example.OutfitLens.Repository.ProductRepository;
import com.example.OutfitLens.Service.AiServiceClient;
import com.example.OutfitLens.Service.VisualSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class VisualSearchServiceImpl implements VisualSearchService {

    private final AiServiceClient aiGrpcClient;
    private final ProductRepository productRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    private static final String CACHE_PREFIX = "visual_search:";
    private static final long CACHE_TTL_HOURS = 24;

    @Transactional(readOnly = true)
    public List<ProductDto> findSimilarProducts(MultipartFile image) {
        if (image == null || image.isEmpty()) {
            return Collections.emptyList();
        }

        String imageHash = hashImage(image);
        String cacheKey = CACHE_PREFIX + imageHash;

        // 1. Проверяем кэш
        @SuppressWarnings("unchecked")
        List<ProductDto> cached = (List<ProductDto>) redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            log.info("Результат найден в кэше для хэша {}", imageHash);
            return cached;
        }

        // 2. Ищем в своей БД через AI
        SimilarityResponse response;
        try {
            response = aiGrpcClient.findSimilarProducts(image);
        } catch (Exception e) {
            log.error("Ошибка при вызове AI-сервиса", e);
            throw new AiServiceException("Сервис временно недоступен", e);
        }

        if (response.productIds() != null && !response.productIds().isEmpty()) {
            List<Product> products = productRepository.findByIdIn(response.productIds());
            List<ProductDto> result = products.stream()
                    .map(this::toDto)
                    .toList();
            cacheResult(cacheKey, result);
            return result;
        }

        // 3. Fallback: внешний поиск (опционально)
        // List<ProductDto> fallback = externalSearchService.searchByImage(image.getBytes());
        // cacheResult(cacheKey, fallback);
        // return fallback;

        return Collections.emptyList();
    }

    private String hashImage(MultipartFile image) {
        try {
            return DigestUtils.sha256Hex(image.getBytes());
        } catch (Exception e) {
            throw new RuntimeException("Не удалось хэшировать изображение", e);
        }
    }

    private void cacheResult(String key, List<ProductDto> result) {
        redisTemplate.opsForValue().set(key, result, CACHE_TTL_HOURS, TimeUnit.HOURS);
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
