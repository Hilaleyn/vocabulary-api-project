package com.hilaleyn.vocabulary_api.controller;


import com.hilaleyn.vocabulary_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class WordController {
    private final UserService userService;


}
