package com.hilaleyn.vocabulary_api.exception;

import lombok.Getter;

@Getter//enuma ulaşmak için lazım önemliiiiii ama diğerleri kullanılmaz

public class ResourceNotFoundException extends RuntimeException {
    private final MessageType messageType; // çok önemli sıkıntı buradaymış

    public ResourceNotFoundException(MessageType messageType) {
        super(messageType.getMessage());
        this.messageType = messageType;
    }



}
