package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Config.CurrentUser;
import com.example.OutfitLens.Dto.TrendDto;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Service.TrendService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trends")
@RequiredArgsConstructor
public class TrendController {

    private final TrendService trendService;

    @GetMapping
    public ResponseEntity<List<TrendDto>> getPersonalizedTrends(@CurrentUser User user) {
        List<TrendDto> trends = trendService.getPersonalizedTrends(user);
        return ResponseEntity.ok(trends);
    }
}
