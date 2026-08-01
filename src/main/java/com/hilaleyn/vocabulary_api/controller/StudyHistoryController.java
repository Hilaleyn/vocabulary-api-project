package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.service.StudyHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StudyHistoryController {
    private final StudyHistoryService studyHistoryService;

}
