package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.QuestionResponse;
import com.hilaleyn.vocabulary_api.dto.SpacedRepetitionResponse;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import com.hilaleyn.vocabulary_api.service.UserWordProgressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/user-word-progress")
@RestController
public class UserWordProgressController {
    private final UserWordProgressService userWordProgressService;



    @PostMapping("/save")
    public ResponseEntity<UserWordProgressResponse> saveWordProgress(@Valid @RequestBody UserWordProgressRequest request) {
        UserWordProgressResponse response = userWordProgressService.saveWordProgress(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


    @GetMapping("/spaced-repetition")
    public ResponseEntity<SpacedRepetitionResponse> getSpacedRepetition(@RequestParam int dailyGoal,@RequestParam int userId) {
        SpacedRepetitionResponse response =userWordProgressService.spacedRepetition(dailyGoal, userId);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/learned-word")
    public ResponseEntity<List<UserWordProgress>> learnedWord(@RequestParam int userId) {
        List<UserWordProgress> response =userWordProgressService.learnedWord(userId);
        return ResponseEntity.ok(response);
    }

}
