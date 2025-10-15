package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Dto.ProductDto;
import com.example.OutfitLens.Service.Impl.ProductServiceImpl;
import com.example.OutfitLens.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceImpl productService;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {
        List<ProductDto> products = productService.findProducts(category, brand, minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        ProductDto product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/{id}/alternatives")
    public ResponseEntity<List<ProductDto>> getBudgetAlternatives(
            @PathVariable Long id,
            @RequestParam(defaultValue = "50.00") BigDecimal maxPrice
    ) {
        List<ProductDto> alternatives = productService.findBudgetAlternatives(id, maxPrice);
        return ResponseEntity.ok(alternatives);
    }
}
