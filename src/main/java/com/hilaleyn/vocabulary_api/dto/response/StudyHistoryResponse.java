package com.hilaleyn.vocabulary_api.dto.response;

import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class StudyHistoryResponse {
    private int id;
    private String sessionId;
    private boolean isCorrect;
    private int timeSpentSeconds;
    private LocalDateTime answeredAt;
    private StudyMode studyMode;

}
