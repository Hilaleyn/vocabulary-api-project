package com.hilaleyn.vocabulary_api.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ErrorMessage {
    private MessageType messageType;
    private LocalDateTime localDateTime;
    private String message;
}
