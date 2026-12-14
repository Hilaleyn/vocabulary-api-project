package com.hilaleyn.vocabulary_api.controller;


import com.hilaleyn.vocabulary_api.dto.request.WordRelationRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordRelationResponse;
import com.hilaleyn.vocabulary_api.service.WordRelationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class WordRelationController {
    private final WordRelationService wordRelationService;

    @PostMapping("/word-relations")
    public ResponseEntity<WordRelationResponse> saveWordRelation(@Valid @RequestBody WordRelationRequest request) {
        WordRelationResponse response = wordRelationService.saveWordRelation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
