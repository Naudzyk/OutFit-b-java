package com.example.OutfitLens.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "retailers")
@Data
public class Retailer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    private String websiteUrl;
    private String affiliateProgramUrl;
    private String logoUrl;
    private boolean isActive = true;
}
