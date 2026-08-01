package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.StudyHistoryRequest;
import com.hilaleyn.vocabulary_api.dto.StudyHistoryResponse;
import com.hilaleyn.vocabulary_api.entity.StudyHistory;
import org.springframework.stereotype.Component;

@Component
public class StudyHistoryMapper {
    public StudyHistory toEntity(StudyHistoryRequest request) {
        StudyHistory studyHistory = new StudyHistory();
        studyHistory.setCorrect(request.isCorrect());
        studyHistory.setSessionId(request.getSessionId());
        studyHistory.setStudyMode(request.getStudyMode());
        studyHistory.setTimeSpentSeconds(request.getTimeSpentSeconds());
        studyHistory.setGivenAnswer(request.getGivenAnswer());
        return studyHistory;
    }

    // entity>dto
    public StudyHistoryResponse toDto(StudyHistory studyHistory) {
        StudyHistoryResponse response = new StudyHistoryResponse();
        response.setAnsweredAt(studyHistory.getAnsweredAt());
        response.setCorrect(studyHistory.isCorrect());
        response.setId(studyHistory.getId());
        response.setStudyMode(studyHistory.getStudyMode());
        response.setTimeSpentSeconds(studyHistory.getTimeSpentSeconds());
        response.setSessionId(studyHistory.getSessionId());
        return response;
    }

}
