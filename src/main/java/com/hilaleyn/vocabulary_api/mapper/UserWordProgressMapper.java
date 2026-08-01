package com.hilaleyn.vocabulary_api.mapper;

import com.hilaleyn.vocabulary_api.dto.UserWordProgressRequest;
import com.hilaleyn.vocabulary_api.dto.UserWordProgressResponse;
import com.hilaleyn.vocabulary_api.entity.UserWordProgress;
import org.springframework.stereotype.Component;

@Component
public class UserWordProgressMapper {

    //dto > entity

    public UserWordProgress toEntity(UserWordProgressRequest request){
        UserWordProgress userWordProgress = new UserWordProgress();
        return userWordProgress;
    }


    public UserWordProgressResponse toDto(UserWordProgress userWordProgress){
        UserWordProgressResponse response = new UserWordProgressResponse();
        response.setLastStudiedAt(userWordProgress.getLastStudiedAt());
        response.setConsecutiveCorrectAnswers(userWordProgress.getConsecutiveCorrectAnswers());
        response.setNextStudyDate(userWordProgress.getNextStudyDate());
        response.setId(userWordProgress.getId());

        return response;
    }
}
