package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.SimilarityResponse;
import org.springframework.web.multipart.MultipartFile;

public interface AiServiceClient {
    SimilarityResponse findSimilarProducts(MultipartFile image);
}
