package com.hilaleyn.vocabulary_api.dto;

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
public class WordExampleResponse {

    private int id;
    private String exampleSentence;
    private String exampleSentenceTranslate;
    private ExampleType exampleType;

}
