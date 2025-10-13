package com.example.OutfitLens.Service.Impl;

import com.example.OutfitLens.Dto.StyleProfileDto;
import com.example.OutfitLens.Dto.StyleQuestionDto;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Repository.StyleProfileRepository;
import com.example.OutfitLens.Service.StyleProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StyleProfileServiceImpl implements StyleProfileService {

    private final StyleProfileRepository styleProfileRepository;

    @Override
    public List<StyleQuestionDto> getStyleTestQuestions() {
        return List.of();
    }

    @Override
    public StyleProfileDto submitStyleTest(User user, List<String> answers) {
        return null;
    }

    @Override
    public StyleProfileDto getUserStyleProfile(User user) {
        return null;
    }
}
