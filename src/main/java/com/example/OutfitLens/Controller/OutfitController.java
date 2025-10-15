package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Config.CurrentUser;
import com.example.OutfitLens.Dto.OutfitDto;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Service.OutfitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/outfits")
@RequiredArgsConstructor
public class OutfitController {

    private final OutfitService outfitService;

    @PostMapping
    public ResponseEntity<OutfitDto> createOutfit(
            @CurrentUser User user,
            @RequestParam String name,
            @RequestParam String occasion,
            @RequestParam String season,
            @RequestBody List<Long> wardrobeItemIds
    ) {
        OutfitDto outfit = outfitService.createOutfit(user, name, occasion, season, wardrobeItemIds);
        return ResponseEntity.ok(outfit);
    }

    @GetMapping
    public ResponseEntity<List<OutfitDto>> getUserOutfits(@CurrentUser User user) {
        List<OutfitDto> outfits = outfitService.getUserOutfits(user);
        return ResponseEntity.ok(outfits);
    }

    @PostMapping("/generate")
    public ResponseEntity<OutfitDto> generateOutfitIdea(
            @CurrentUser User user,
            @RequestParam String occasion,
            @RequestParam String season
    ) {
        OutfitDto outfit = outfitService.generateOutfitIdea(user, occasion, season);
        return ResponseEntity.ok(outfit);
    }
}
