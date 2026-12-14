package com.hilaleyn.vocabulary_api.dto.response;

import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class QuestionResponse {
//soru çözümü için gerekli şeyleri düşün
    private int wordId;
    private StudyMode studyMode;
    private String questionText;
    private List<String> option;

}
