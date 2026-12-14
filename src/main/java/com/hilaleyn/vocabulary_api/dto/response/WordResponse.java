package com.hilaleyn.vocabulary_api.dto.response;

import com.hilaleyn.vocabulary_api.entity.enums.WordPartOfSpeech;
import com.hilaleyn.vocabulary_api.entity.enums.WordProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WordResponse {
    private int id;
    private String englishWord;
    private String pronunciationUrl;
    private WordProficiencyLevel proficiencyLevel;
    private WordPartOfSpeech partOfSpeech;
    private List<WordMeaningResponse> wordMeanings;
    private List<WordExampleResponse> wordExamples;

}
