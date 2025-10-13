package com.example.OutfitLens.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table
@Data
public class WardrobeItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Может быть:
    // - товар из твоей БД (product_id)
    // - или пользовательская вещь (без product_id)
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // Для пользовательских вещей:
    private String customName;      // "Моя чёрная куртка"
    private String customImageUrl;  // фото из галереи
    private String category;        // "jacket", "jeans"
    private String color;           // "black"

    private LocalDateTime addedAt = LocalDateTime.now();


}
