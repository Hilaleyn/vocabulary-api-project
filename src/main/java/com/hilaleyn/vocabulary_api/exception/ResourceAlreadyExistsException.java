package com.hilaleyn.vocabulary_api.exception;

import lombok.Getter;

@Getter
public class ResourceAlreadyExistsException extends RuntimeException {
    private final MessageType messageType;

    public ResourceAlreadyExistsException (MessageType messageType) {
        super(messageType.getMessage());
        this.messageType=messageType;
    }
}


