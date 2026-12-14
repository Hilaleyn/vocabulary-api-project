package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.request.WordMeaningRequest;
import com.hilaleyn.vocabulary_api.dto.response.WordMeaningResponse;
import com.hilaleyn.vocabulary_api.entity.WordMeaning;
import org.springframework.stereotype.Component;

@Component
public class WordMeaningMapper {

    // dto > entity
    public static WordMeaning toEntity(WordMeaningRequest request) {
        WordMeaning wordMeaning = new WordMeaning();

        wordMeaning.setTurkishMeaning(request.getTurkishMeaning());
        wordMeaning.setEnglishDescription(request.getEnglishDescription());

        return wordMeaning;
    }

    // entity > dto
    public WordMeaningResponse toDto(WordMeaning wordMeaning) {
        WordMeaningResponse response = new WordMeaningResponse();

        response.setTurkishMeaning(wordMeaning.getTurkishMeaning());
        response.setEnglishDescription(wordMeaning.getEnglishDescription());
        response.setId(wordMeaning.getId());
        return response;
    }


}
