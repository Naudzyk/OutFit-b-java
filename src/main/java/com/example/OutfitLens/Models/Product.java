package com.example.OutfitLens.Models;

import com.example.OutfitLens.Models.Enum.Gender;
import com.example.OutfitLens.Models.Enum.Season;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Уникальный внешний ID (например, артикул из Wildberries)
    @Column(unique = true)
    private String externalId;

    // Название товара
    @Column(nullable = false)
    private String name;

    // Описание (опционально)
    private String description;

    // Ссылка на товар в магазине
    @Column(nullable = false)
    private String productUrl;

    // Прямая ссылка на главное изображение
    @Column(nullable = false)
    private String imageUrl;

    // Дополнительные изображения (можно хранить как JSON или отдельную таблицу)
    @ElementCollection
    @CollectionTable(name = "product_additional_images", joinColumns = @JoinColumn(name = "product_id"))
    private Set<String> additionalImages = new HashSet<>();

    // Цена
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Валюта (USD, RUB, EUR)
    @Column(nullable = false, length = 3)
    private String currency = "RUB";

    // Бренд
    @Column(nullable = false)
    private String brand;

    // Категория: "dress", "jeans", "sneakers", "handbag"
    @Column(nullable = false)
    private String category;

    // Подкатегория: "slim-fit jeans", "maxi dress"
    private String subcategory;

    // Пол: UNISEX, MALE, FEMALE
    @Enumerated(EnumType.STRING)
    private Gender gender = Gender.UNISEX;

    // Размеры (можно сделать отдельную сущность, но для MVP — строка)
    private String availableSizes; // например: "XS,S,M,L"

    // Цвета (основной и дополнительные)
    private String primaryColor;
    @ElementCollection
    @CollectionTable(name = "product_colors", joinColumns = @JoinColumn(name = "product_id"))
    private Set<String> colors = new HashSet<>();

    // Сезон: SPRING, SUMMER, AUTUMN, WINTER
    @Enumerated(EnumType.STRING)
    private Season season;

    // Стилевые теги: "minimalist", "vintage", "athleisure"
    @ElementCollection
    @CollectionTable(name = "product_style_tags", joinColumns = @JoinColumn(name = "product_id"))
    private Set<String> styleTags = new HashSet<>();

    // Источник (магазин): "Zara", "Wildberries"
    @Column(nullable = false)
    private String retailer;

    // Партнёрская ссылка (если используется)
    private String affiliateLink;

    // Флаг: является ли товар "в тренде"
    private boolean isTrending = false;

    // Цена для сравнения (чтобы показывать "было/стало")
    private BigDecimal originalPrice;

    // Дата добавления в базу
    private LocalDateTime createdAt = LocalDateTime.now();

    // Дата последнего обновления цены/наличия
    private LocalDateTime lastUpdated = LocalDateTime.now();

    // === Связи ===

    // Бюджетные аналоги (самосвязь)
    @ManyToMany
    @JoinTable(
            name = "product_alternatives",
            joinColumns = @JoinColumn(name = "premium_product_id"),
            inverseJoinColumns = @JoinColumn(name = "budget_product_id")
    )
    private Set<Product> budgetAlternatives = new HashSet<>();

    // Премиум-аналоги
    @ManyToMany(mappedBy = "budgetAlternatives")
    private Set<Product> premiumAlternatives = new HashSet<>();
}
