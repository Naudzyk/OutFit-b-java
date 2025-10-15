package com.example.OutfitLens.Controller;

import com.example.OutfitLens.Config.CurrentUser;
import com.example.OutfitLens.Dto.StyleProfileDto;
import com.example.OutfitLens.Dto.StyleQuestionDto;
import com.example.OutfitLens.Models.User;
import com.example.OutfitLens.Service.StyleProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/style-test")
@RequiredArgsConstructor
public class StyleTestController {

    private final StyleProfileService styleProfileService;

    @GetMapping("/questions")
    public ResponseEntity<List<StyleQuestionDto>> getQuestions() {
        List<StyleQuestionDto> questions = styleProfileService.getStyleTestQuestions();
        return ResponseEntity.ok(questions);
    }

    @PostMapping("/submit")
    public ResponseEntity<StyleProfileDto> submitTest(
            @CurrentUser User user,
            @RequestBody List<String> answers
    ) {
        StyleProfileDto profile = styleProfileService.submitStyleTest(user, answers);
        return ResponseEntity.ok(profile);
    }

    @GetMapping("/profile")
    public ResponseEntity<StyleProfileDto> getUserProfile(@CurrentUser User user) {
        StyleProfileDto profile = styleProfileService.getUserStyleProfile(user);
        return ResponseEntity.ok(profile);
    }
}
