package com.natwest.accounts.exception;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ErrorResponse {

    private String message;
    private int status;
    private LocalDateTime timestampe;
    private String path;

    public ErrorResponse(String message, int status, String path) {
        this.message = message;
        this.status = status;
        this.timestampe = LocalDateTime.now();
        this.path = path;
    }
}
