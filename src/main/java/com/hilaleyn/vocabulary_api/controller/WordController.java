package com.hilaleyn.vocabulary_api.controller;


import com.hilaleyn.vocabulary_api.dto.request.WordRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordResponse;
import com.hilaleyn.vocabulary_api.service.WordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor

@RestController
public class WordController {
    private final WordService wordService;
    @PostMapping("/word")
    public ResponseEntity<WordResponse> saveWord(@Valid @RequestBody WordRequest request) {
        WordResponse response = wordService.saveWord(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
