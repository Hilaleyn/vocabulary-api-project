package com.hilaleyn.vocabulary_api.service;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class WordService {
    private final UserRepository userRepository;


}
