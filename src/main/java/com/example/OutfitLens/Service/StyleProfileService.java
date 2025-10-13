package com.example.OutfitLens.Service;

import com.example.OutfitLens.Dto.StyleProfileDto;
import com.example.OutfitLens.Dto.StyleQuestionDto;
import com.example.OutfitLens.Models.User;

import java.util.List;

public interface StyleProfileService {
    List<StyleQuestionDto> getStyleTestQuestions();
    StyleProfileDto submitStyleTest(User user, List<String> answers);
    StyleProfileDto getUserStyleProfile(User user);
}
