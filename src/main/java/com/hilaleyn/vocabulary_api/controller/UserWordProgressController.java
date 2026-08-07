package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.SpacedRepetitionResponse;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import com.hilaleyn.vocabulary_api.service.UserWordProgressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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


}
