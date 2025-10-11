package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.Trend;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrendRepositiry extends JpaRepository<Trend,Long> {
}
