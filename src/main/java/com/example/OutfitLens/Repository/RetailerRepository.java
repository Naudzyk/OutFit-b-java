package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.Retailer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RetailerRepository extends JpaRepository<Retailer,Long> {
}
