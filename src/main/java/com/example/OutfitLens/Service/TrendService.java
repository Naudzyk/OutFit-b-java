package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.TrendDto;
import com.example.OutfitLens.Models.User;

import java.util.List;

public interface TrendService {
    List<TrendDto> getPersonalizedTrends(User user);
}
