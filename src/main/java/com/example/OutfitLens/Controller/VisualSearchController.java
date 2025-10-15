package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Service.Impl.VisualSearchServiceImpl;
import com.example.OutfitLens.Service.VisualSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class VisualSearchController {

    private final VisualSearchServiceImpl visualSearchService;

    @PostMapping("/by-image")
    public ResponseEntity<List<ProductDto>> searchByImage(
            @RequestParam("image") MultipartFile image
    ) {
        if (image == null || image.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        List<ProductDto> results = visualSearchService.findSimilarProducts(image);
        return ResponseEntity.ok(results);
    }
}
