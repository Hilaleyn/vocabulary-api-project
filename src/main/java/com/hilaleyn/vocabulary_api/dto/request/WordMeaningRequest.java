package com.hilaleyn.vocabulary_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WordMeaningRequest {

    @NotBlank
    private String turkishMeaning;
    @NotBlank
    private String englishDescription;

    private int wordId; //unutma

}
