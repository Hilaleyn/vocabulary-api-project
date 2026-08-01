package com.hilaleyn.vocabulary_api.dto;

import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class StudyHistoryRequest {

    private String sessionId;
    private boolean isCorrect;
    private StudyMode studyMode;
    private int timeSpentSeconds;
    private int wordId;
    private int userId;
    private String givenAnswer; // şu kelimeye şu cevabı vermiştin ama doğrusu şu şu kelime olacak diyilebilir
}
