package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import com.hilaleyn.vocabulary_api.entity.enums.StudyMode;
import com.hilaleyn.vocabulary_api.service.StudyHistoryService;
import org.springframework.stereotype.Component;

@Component
public class UserWordProgressMapper {

    //dto > entity

    public UserWordProgress toEntity(UserWordProgressRequest request){
        UserWordProgress userWordProgress = new UserWordProgress();
        return userWordProgress;
    }


    public UserWordProgressResponse toDto(UserWordProgress userWordProgress, StudyMode selectMode){
        UserWordProgressResponse response = new UserWordProgressResponse();
        response.setLastStudiedAt(userWordProgress.getLastStudiedAt());
        response.setConsecutiveCorrectAnswers(userWordProgress.getConsecutiveCorrectAnswers());
        response.setNextStudyDate(userWordProgress.getNextStudyDate());
        response.setId(userWordProgress.getId());
        response.setLastStudiedAt(userWordProgress.getLastStudiedAt());
        response.setSelectMode(selectMode);
        return response;
    }
}
