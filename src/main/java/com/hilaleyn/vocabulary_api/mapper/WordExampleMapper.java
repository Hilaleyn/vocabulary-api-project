package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.request.WordExampleRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordExampleResponse;
import com.hilaleyn.vocabulary_api.entity.WordExample;
import org.springframework.stereotype.Component;

@Component
public class WordExampleMapper {
    // dto > entity
    public WordExample toEntity(WordExampleRequest request) {
        WordExample wordExample = new WordExample();
        wordExample.setExampleSentence(request.getExampleSentence());
        wordExample.setExampleSentenceTranslate(request.getExampleSentenceTranslate());
        wordExample.setExampleType(request.getExampleType());
        return wordExample;
    }

    // entity > dto
    public WordExampleResponse toDto(WordExample wordExample) {
        WordExampleResponse response = new WordExampleResponse();
        response.setExampleSentence(wordExample.getExampleSentence());
        response.setExampleSentenceTranslate(wordExample.getExampleSentenceTranslate());
        response.setId(wordExample.getId());
        response.setExampleType(wordExample.getExampleType());
        return response;
    }

}
