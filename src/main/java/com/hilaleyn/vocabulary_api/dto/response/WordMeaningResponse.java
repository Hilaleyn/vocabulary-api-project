package com.hilaleyn.vocabulary_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WordMeaningResponse {

    private int id;
    private String turkishMeaning;
    private String englishDescription;

}
