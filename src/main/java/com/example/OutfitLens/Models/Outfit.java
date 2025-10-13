package com.example.OutfitLens.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Outfit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String name; // "Повседневный образ", "Деловой стиль"
    private String occasion; // "работа", "свидание", "отдых"
    private String season; // "весна", "лето"

    @ManyToMany
    @JoinTable(
            name = "outfit_wardrobe_items",
            joinColumns = @JoinColumn(name = "outfit_id"),
            inverseJoinColumns = @JoinColumn(name = "wardrobe_item_id")
    )
    private Set<WardrobeItem> items = new HashSet<>();

    private LocalDateTime createdAt = LocalDateTime.now();
}
