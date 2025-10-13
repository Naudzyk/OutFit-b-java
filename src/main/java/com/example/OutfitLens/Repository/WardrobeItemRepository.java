package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Models.WardrobeItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WardrobeItemRepository extends JpaRepository<WardrobeItem,Long> {
    List<WardrobeItem> findByUser(User user);
}
