package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.WordRequest;
import com.hilaleyn.vocabulary_api.dto.WordResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import org.springframework.stereotype.Component;

@Component
public class WordMapper {
    //dto > entity
    public Word toEntity(WordRequest request) {
        Word word = new Word();
        word.setEnglishWord(request.getEnglishWord());
        word.setPartOfSpeech(request.getPartOfSpeech());
        word.setPronunciationUrl(request.getPronunciationUrl());
        word.setProficiencyLevel(request.getProficiencyLevel());
        return word;
    }

    public WordResponse toDto(Word word) {
        WordResponse response = new WordResponse();
        response.setEnglishWord(word.getEnglishWord());
        response.setId(word.getId());
        response.setPartOfSpeech(word.getPartOfSpeech());
        response.setPronunciationUrl(word.getPronunciationUrl());
        response.setProficiencyLevel(word.getProficiencyLevel());
        return response;
    }

}
