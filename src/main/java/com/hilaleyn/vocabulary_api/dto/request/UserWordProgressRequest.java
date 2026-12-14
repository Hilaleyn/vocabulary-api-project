package com.hilaleyn.vocabulary_api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserWordProgressRequest {

    private int wordId;
    private int userId;
    private boolean correct;
}
