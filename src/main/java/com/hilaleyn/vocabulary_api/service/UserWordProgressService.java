package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.mapper.UserWordProgressMapper;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import com.hilaleyn.vocabulary_api.repository.UserWordProgressRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserWordProgressService {
    private final UserWordProgressRepository userWordProgressRepository;
    private final UserWordProgressMapper userWordProgressMapper;
    private final UserRepository userRepository;
    private final WordRepository wordRepository;

    public UserWordProgressResponse saveWordProgress(UserWordProgressRequest request) {

        Word word = wordRepository.findById(request.getWordId()).orElseThrow();
        User user = userRepository.findById(request.getUserId()).orElseThrow();

        return null;//şimdilik hata vermesin diye null düzelt
    }
}
