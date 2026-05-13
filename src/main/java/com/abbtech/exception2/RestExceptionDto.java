package com.abbtech.exception2;

import java.time.LocalDateTime;

public class RestExceptionDto {

    private String message;
    private String path;
    private LocalDateTime timestamp;
    private int status;

    public RestExceptionDto(String message, String path, LocalDateTime timestamp, int status) {
        this.message = message;
        this.path = path;
        this.timestamp = timestamp;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }
}
