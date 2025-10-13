package com.example.OutfitLens.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "style_profiles")
@Data
public class StyleProfile {
    @Id
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Стилевые оси (шкалы от 0 до 100)
    private int minimalism;      // 0 = максимал, 100 = минимализм
    private int streetwear;      // 0 = классика, 100 = уличный стиль
    private int vintage;         // 0 = современное, 100 = винтаж
    private int boho;            // 0 = строгость, 100 = бохо
    private int business;        // 0 = casual, 100 = деловой

    // Цветовые предпочтения
    private String dominantColors; // "neutral,earth" или JSON

    // Любимые категории
    private String preferredCategories; // "dresses,skirts"

    private LocalDateTime completedAt;
}
