package com.hilaleyn.vocabulary_api.dto.response;

import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class StudyUserWordResponse {
    private WordResponse word;
    private StudyMode studyMode;
}
