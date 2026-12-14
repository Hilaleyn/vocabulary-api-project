package com.hilaleyn.vocabulary_api.dto.request;

import com.hilaleyn.vocabulary_api.entity.enums.WordRelationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter


public class WordRelationRequest {

    private WordRelationType relationType;
    private int firstWordId;
    private int secondWordId;
}
