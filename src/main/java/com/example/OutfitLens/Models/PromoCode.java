package com.example.OutfitLens.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "promo_codes")
@Data
public class PromoCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code; // например: "FASHION20"

    @ManyToOne
    @JoinColumn(name = "retailer_id", nullable = false)
    private Retailer retailer;

    private String description; // "20% на всё"
    private LocalDateTime validFrom;
    private LocalDateTime validUntil;
    private boolean isActive = true;
    private Integer usageLimit; // макс. использований
    private Integer usageCount = 0;
}
