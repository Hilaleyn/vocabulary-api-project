package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.dto.response.QuestionResponse;
import com.hilaleyn.vocabulary_api.dto.request.StudyHistoryRequest;
import com.hilaleyn.vocabulary_api.dto.response.StudyHistoryResponse;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import com.hilaleyn.vocabulary_api.service.StudyHistoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/study-history")
@RequiredArgsConstructor
public class StudyHistoryController {
    private final StudyHistoryService studyHistoryService;

    @GetMapping("/question")
    public ResponseEntity<QuestionResponse> getQuestion(@RequestParam int wordId , @RequestParam StudyMode studyMode) {
        QuestionResponse response =studyHistoryService.question(wordId, studyMode);
        return ResponseEntity.ok(response);

    }


    @PostMapping("/save")
    public ResponseEntity<StudyHistoryResponse> saveStudyHistory(@Valid @RequestBody StudyHistoryRequest request) {
        StudyHistoryResponse response = studyHistoryService.saveStudyHistory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
