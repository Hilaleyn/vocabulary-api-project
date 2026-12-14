package com.hilaleyn.vocabulary_api.dto.request;

import com.hilaleyn.vocabulary_api.entity.enums.ExampleType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WordExampleRequest {

    @NotBlank
    private String exampleSentence;
    @NotBlank
    private String exampleSentenceTranslate;
    private ExampleType exampleType;
    private int wordId;
}
