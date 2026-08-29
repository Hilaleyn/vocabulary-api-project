package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.WordRequest;
import com.hilaleyn.vocabulary_api.dto.WordResponse;
import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.enums.ExampleType;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class WordMapper {
    private final WordMeaningMapper wordMeaningMapper;
    private final WordExampleMapper wordExampleMapper;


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
        response.setWordExamples(word.getWordExamples().stream().filter(exampleSentence-> exampleSentence.getExampleType()==ExampleType.STUDY_SENTENCE)
                .map(wordExampleMapper::toDto)
                .toList());
        response.setWordMeanings(word.getWordMeanings().stream()
                .map(wordMeaningMapper::toDto)
                .toList());
        return response;
    }

}
