package org.project.tempo.tempo.domain.transaction.exception;

import lombok.Getter;

@Getter
public class FoundException extends RuntimeException {

    private final int code;
    private final String message;
    public FoundException(String message) {
        this.code = 409;
        this.message = message;
    }
}
