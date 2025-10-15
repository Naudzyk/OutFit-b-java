package com.example.OutfitLens.Service.Impl;

import com.example.OutfitLens.Dto.OutfitDto;
import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Dto.WardrobeItemDto;
import com.example.OutfitLens.Models.Outfit;
import com.example.OutfitLens.Models.Product;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Models.WardrobeItem;
import com.example.OutfitLens.Repository.OutfitRepository;
import com.example.OutfitLens.Repository.WardrobeItemRepository;
import com.example.OutfitLens.Service.OutfitService;
import com.example.OutfitLens.Service.ProductService;
import com.example.OutfitLens.Service.StyleProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OutfitServiceImpl implements OutfitService {

    private final OutfitRepository outfitRepository;
    private final WardrobeItemRepository wardrobeItemRepository;
    private final ProductService productService;
    private final StyleProfileService styleProfileService;


    @Override
    public OutfitDto createOutfit(User user, String name, String occasion, String season, List<Long> wardrobeItemIds) {
        Outfit outfit = new Outfit();
        outfit.setUser(user);
        outfit.setName(name);
        outfit.setOccasion(occasion);
        outfit.setSeason(season);

        List<WardrobeItem> items = wardrobeItemRepository.findAllById(wardrobeItemIds);
        if (items.size() != wardrobeItemIds.size()) {
            throw new RuntimeException("Некоторые вещи не найдены");
        }
        outfit.setItems(new HashSet<>(items));

        Outfit saved = outfitRepository.save(outfit);
        return toDto(saved, Collections.emptyList());
    }

    @Transactional(readOnly = true)
    @Override
    public List<OutfitDto> getUserOutfits(User user) {
        return outfitRepository.findByUser(user).stream()
                .map(outfit -> {
                    List<ProductDto> recommendations = getRecommendationsForOutfit(outfit);
                    return toDto(outfit, recommendations);
                })
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Override
    public List<ProductDto> getRecommendationsForOutfit(Outfit outfit) {
        Set<String> categoriesInOutfit = outfit.getItems().stream()
                .map(item -> item.getProduct() != null ? item.getProduct().getCategory() : item.getCategory())
                .collect(Collectors.toSet());

        List<String> missingCategories = new ArrayList<>();
        for (String category : categoriesInOutfit) {
            List<String> compatible = STYLE_RULES.getOrDefault(category, Collections.emptyList());
            for (String comp : compatible) {
                if (!categoriesInOutfit.contains(comp)) {
                    missingCategories.add(comp);
                }
            }
        }

        // Убираем дубли
        missingCategories = new ArrayList<>(new LinkedHashSet<>(missingCategories));

        // Получаем товары для недостающих категорий
        List<ProductDto> recommendations = new ArrayList<>();
        for (String cat : missingCategories.subList(0, Math.min(3, missingCategories.size()))) {
            // В реальности — фильтрация по стилю пользователя
            List<ProductDto> products = productService.findProducts(cat, null, null, null);
            if (!products.isEmpty()) {
                recommendations.add(products.get(0)); // берём первый
            }
        }

        return recommendations;
    }

    @Transactional(readOnly = true)
    @Override
    public OutfitDto generateOutfitIdea(User user, String occasion, String season) {
        // 1. Получаем гардероб пользователя
        List<WardrobeItem> wardrobe = wardrobeItemRepository.findByUser(user);
        if (wardrobe.isEmpty()) {
            throw new RuntimeException("Ваш гардероб пуст. Добавьте хотя бы одну вещь.");
        }

        // 2. Получаем стилевой профиль
        // StyleProfileDto profile = styleProfileService.getUserStyleProfile(user);

        // 3. Выбираем случайные вещи (в реальности — по правилам и стилю)
        Random random = new Random();
        Set<WardrobeItem> selectedItems = new HashSet<>();
        if (wardrobe.size() >= 3) {
            selectedItems.add(wardrobe.get(random.nextInt(wardrobe.size())));
            selectedItems.add(wardrobe.get(random.nextInt(wardrobe.size())));
            selectedItems.add(wardrobe.get(random.nextInt(wardrobe.size())));
        } else {
            selectedItems.addAll(wardrobe);
        }

        // 4. Создаём образ
        Outfit outfit = new Outfit();
        outfit.setUser(user);
        outfit.setName("Сгенерированный образ");
        outfit.setOccasion(occasion);
        outfit.setSeason(season);
        outfit.setItems(selectedItems);

        Outfit saved = outfitRepository.save(outfit);
        List<ProductDto> recommendations = getRecommendationsForOutfit(saved);
        return toDto(saved, recommendations);
    }

    private OutfitDto toDto(Outfit outfit, List<ProductDto> recommendations) {
        List<WardrobeItemDto> items = outfit.getItems().stream()
                .map(this::toWardrobeItemDto)
                .collect(Collectors.toList());

        return new OutfitDto(
                outfit.getId(),
                outfit.getName(),
                outfit.getOccasion(),
                outfit.getSeason(),
                items,
                recommendations
        );
    }

    private WardrobeItemDto toWardrobeItemDto(WardrobeItem item) {
        return new WardrobeItemDto(
                item.getId(),
                item.getProduct() != null ? toProductDto(item.getProduct()) : null,
                item.getCustomName(),
                item.getCustomImageUrl(),
                item.getCategory(),
                item.getColor()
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
