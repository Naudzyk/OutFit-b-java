package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.PromoCodeDto;

import java.util.List;

public interface PromoCodeService {
    List<PromoCodeDto> getActivePromoCodes(String retailer);
}
