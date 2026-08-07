package com.hilaleyn.vocabulary_api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserWordProgressResponse {
    private int id;

    private int consecutiveCorrectAnswers;

    private LocalDateTime lastStudiedAt;

    private LocalDate nextStudyDate;
}
