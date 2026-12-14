package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.request.WordExampleRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordExampleResponse;
import com.hilaleyn.vocabulary_api.service.WordExampleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WordExampleController {
    private final WordExampleService wordExampleService;


    @PostMapping("/word-examples")
    public ResponseEntity<WordExampleResponse> saveWordExample(@Valid @RequestBody WordExampleRequest request) {
        WordExampleResponse response = wordExampleService.saveWordExample(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
