package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.Outfit;
import com.example.OutfitLens.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutfitRepository extends JpaRepository<Outfit,Long> {
    List<Outfit> findByUser(User user);
}
