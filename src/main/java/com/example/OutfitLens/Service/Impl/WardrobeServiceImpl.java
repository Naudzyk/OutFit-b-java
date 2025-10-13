package com.example.OutfitLens.Service.Impl;

import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Dto.WardrobeItemDto;
import com.example.OutfitLens.Models.Product;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Models.WardrobeItem;
import com.example.OutfitLens.Repository.ProductRepository;
import com.example.OutfitLens.Repository.WardrobeItemRepository;
import com.example.OutfitLens.Service.WardrobeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WardrobeServiceImpl implements WardrobeService {

    private final WardrobeItemRepository wardrobeItemRepository;
    private final ProductRepository productRepository;

    @Transactional
    @Override
    public WardrobeItemDto addItemToWardrobe(User user, Long productId, String customName, String customImageUrl) {
        WardrobeItem item = new WardrobeItem();
        item.setUser(user);

        if (productId != null) {
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Товар не найден"));
            item.setProduct(product);
        } else {
            item.setCustomName(customName);
            item.setCustomImageUrl(customImageUrl);
            // Определи категорию и цвет по customName (или запроси у пользователя)
            item.setCategory("unknown");
            item.setColor("unknown");
        }

        WardrobeItem saved = wardrobeItemRepository.save(item);
        return toDto(saved);

    }

    @Transactional(readOnly = true)
    @Override
    public List<WardrobeItemDto> getUserWardrobe(User user) {
        return wardrobeItemRepository.findByUser(user).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private WardrobeItemDto toDto(WardrobeItem item) {
        return new WardrobeItemDto(
                item.getId(),
                item.getProduct() != null ? toProductDto(item.getProduct()) : null,
                item.getCustomName(),
                item.getCustomImageUrl(),
                item.getCategory(),
                item.getColor()
        );
    }

    private ProductDto toProductDto(Product product){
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
