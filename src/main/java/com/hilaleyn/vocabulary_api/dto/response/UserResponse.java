package com.hilaleyn.vocabulary_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    //kayıt olduğu bilgiler
    private int id;
    private String username;
    private String email;
    private LocalDateTime createdAt;

    private int dailyGoal;

}
