package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.Trend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TrendRepository extends JpaRepository<Trend,Long> {
    List<Trend> findByValidUntilAfterAndIsActiveTrue(LocalDateTime now);
}
