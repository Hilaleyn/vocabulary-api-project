package com.hilaleyn.vocabulary_api.controller;

import com.hilaleyn.vocabulary_api.service.UserWordProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class UserWordProgressController {
    private final UserWordProgressService userWordProgressService;

}
