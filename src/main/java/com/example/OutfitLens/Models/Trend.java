package com.example.OutfitLens.Models;

import com.example.OutfitLens.Models.Enum.Season;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "trends")
@Data
public class Trend {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // "Cargo pants", "Balletcore"

    private String description;
    private String category; // "bottoms", "aesthetic"
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private Season season;

    private LocalDateTime validFrom;
    private LocalDateTime validUntil;
    private boolean isActive = true;

    // Связь с товарами (опционально)
    @ManyToMany
    @JoinTable(name = "trend_products",
            joinColumns = @JoinColumn(name = "trend_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id"))
    private Set<Product> featuredProducts = new HashSet<>();
}
