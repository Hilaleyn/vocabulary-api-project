package com.hilaleyn.vocabulary_api.service;

import com.hilaleyn.vocabulary_api.dto.request.WordMeaningRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordMeaningResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.WordMeaning;
import com.hilaleyn.vocabulary_api.exception.MessageType;
import com.hilaleyn.vocabulary_api.exception.ResourceNotFoundException;
import com.hilaleyn.vocabulary_api.mapper.WordMeaningMapper;
import com.hilaleyn.vocabulary_api.repository.WordMeaningRepository;
import com.hilaleyn.vocabulary_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class WordMeaningService {
    private final WordMeaningRepository wordMeaningRepository;
    private final WordRepository wordRepository;
    private final WordMeaningMapper wordMeaningMapper;

    public WordMeaningResponse saveWordMeaning(WordMeaningRequest request) {

        Word word =wordRepository.findById(request.getWordId()).orElseThrow(() -> new ResourceNotFoundException(MessageType.WORD_NOT_FOUND));

        WordMeaning wordMeaning = wordMeaningMapper.toEntity(request);
        wordMeaning.setWord(word);
        wordMeaningRepository.save(wordMeaning);
        return wordMeaningMapper.toDto(wordMeaning); // bul çevir set et kaydet
    }

}

