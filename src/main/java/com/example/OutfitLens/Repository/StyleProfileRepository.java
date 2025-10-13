package com.example.OutfitLens.Repository;

import com.example.OutfitLens.Models.StyleProfile;
import com.example.OutfitLens.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StyleProfileRepository extends JpaRepository<StyleProfile,Long> {
    Optional<StyleProfile> findByUser(User user);
}
