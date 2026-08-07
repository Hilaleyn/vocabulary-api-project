package com.hilaleyn.vocabulary_api.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum MessageType {

    USER_NOT_FOUND("The user you are looking for was not found", HttpStatus.NOT_FOUND),
    WORD_NOT_FOUND("No word found for this id", HttpStatus.NOT_FOUND),
    WORD_ALREADY("This word already exists",HttpStatus.CONFLICT),
    EMAIL_ALREADY("This email address already exists", HttpStatus.CONFLICT);

    private final String message;
    private final HttpStatus httpStatus;

    MessageType(String message, HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
        this.message=message;

    }



}
