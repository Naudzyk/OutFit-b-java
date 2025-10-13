package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByIdIn(List<Long> ids);

    List<Product> findByCategory(String category);

    List<Product> findByBrand(String brand);

    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);

    List<Product> findByIsTrendingTrue();

    @Query("SELECT p FROM Product p " +
            "WHERE p.category = :category " +
            "AND p.price <= :maxPrice " +
            "AND p.id != :excludeId " +
            "ORDER BY p.price ASC")
    List<Product> findBudgetAlternatives(
            @Param("category") String category,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("excludeId") Long excludeId
    );
}
