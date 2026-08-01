package com.hilaleyn.vocabulary_api.dto;

import com.hilaleyn.vocabulary_api.entity.Word;
import com.hilaleyn.vocabulary_api.entity.enums.WordRelationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class WordRelationResponse {

    private int id;
    private WordRelationType relationType;
    private int firstWordId;
    private int secondWordId;

}
