package ru.codekitchen.controller.exception;

import java.time.LocalDateTime;

// класс представляет собой тело ответа в ResponseEntity
public class ExceptionResponse {
    private final int status;   // код статуса ответа
    private final String message;   // текст ошики
    private final LocalDateTime timestamp;

    public ExceptionResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
