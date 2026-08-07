package com.hilaleyn.vocabulary_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserWordProgressRequest {

    private int wordId;
    private int userId;
    private boolean isCorrect;
}
