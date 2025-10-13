package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.ProductDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface VisualSearchService {
    List<ProductDto> findSimilarProducts(MultipartFile image);
}
