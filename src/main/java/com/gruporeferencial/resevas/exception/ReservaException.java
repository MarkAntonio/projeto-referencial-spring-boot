package com.gruporeferencial.resevas.exception;

import org.springframework.http.HttpStatus;

public class ReservaException extends RuntimeException {

    private final HttpStatus status;

    public ReservaException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
