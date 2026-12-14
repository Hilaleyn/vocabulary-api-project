package com.hilaleyn.vocabulary_api.dto.request;

import com.hilaleyn.vocabulary_api.entity.enums.WordPartOfSpeech;
import com.hilaleyn.vocabulary_api.entity.enums.WordProficiencyLevel;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WordRequest {

    @NotBlank
    private String englishWord;

    private String pronunciationUrl;

    private WordProficiencyLevel proficiencyLevel;

    private WordPartOfSpeech partOfSpeech;

}
