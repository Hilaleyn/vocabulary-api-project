package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.request.WordMeaningRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordMeaningResponse;
import com.hilaleyn.vocabulary_api.service.WordMeaningService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WordMeaningController {
    private final WordMeaningService wordMeaningService;

    @PostMapping("/word-meaning")
    public ResponseEntity<WordMeaningResponse> saveWordMeaning(@Valid @RequestBody WordMeaningRequest request) {
        WordMeaningResponse response = wordMeaningService.saveWordMeaning(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
