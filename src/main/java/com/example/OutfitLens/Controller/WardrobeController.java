package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Config.CurrentUser;
import com.example.OutfitLens.Dto.WardrobeItemDto;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Service.WardrobeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wardrobe")
@RequiredArgsConstructor
public class WardrobeController {

    private final WardrobeService wardrobeService;

    @PostMapping("/items")
    public ResponseEntity<WardrobeItemDto> addItemToWardrobe(
            @CurrentUser User user,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) String customName,
            @RequestParam(required = false) String customImageUrl
    ) {
        WardrobeItemDto item = wardrobeService.addItemToWardrobe(user, productId, customName, customImageUrl);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/items")
    public ResponseEntity<List<WardrobeItemDto>> getUserWardrobe(@CurrentUser User user) {
        List<WardrobeItemDto> items = wardrobeService.getUserWardrobe(user);
        return ResponseEntity.ok(items);
    }
}
