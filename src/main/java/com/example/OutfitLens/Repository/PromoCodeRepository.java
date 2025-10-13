package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.PromoCode;
import com.example.OutfitLens.Models.Retailer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PromoCodeRepository extends JpaRepository<PromoCode,Long> {
    List<PromoCode> findByRetailerAndValidUntilAfterAndIsActiveTrue(
            Retailer retailer,
            LocalDateTime now
    );
}
