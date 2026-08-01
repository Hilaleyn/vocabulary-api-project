package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.StudyHistoryRequest;
import com.hilaleyn.vocabulary_api.dto.StudyHistoryResponse;
import com.hilaleyn.vocabulary_api.entity.User;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.mapper.StudyHistoryMapper;
import com.hilaleyn.vocabulary_api.repository.StudyHistoryRepository;
import com.hilaleyn.vocabulary_api.repository.UserRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StudyHistoryService {
    private final StudyHistoryRepository studyHistoryRepository;
    private final StudyHistoryMapper studyHistoryMapper;
    private final WordRepository wordRepository;
    private final UserRepository userRepository;

    public StudyHistoryResponse saveStudyHistory(StudyHistoryRequest request) {
        Word word = wordRepository.findById(request.getWordId()).orElseThrow();
        User user = userRepository.findById(request.getUserId()).orElseThrow();
        return null;// şimdilik hata vermesin diye null düzelt
    }


}
