package ru.codekitchen.controller.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice   // глобальный обработчик для всех контроллеров
public class GlobalExceptionHandler {

    @ExceptionHandler   // метод, кот ловит ошибки
    public ResponseEntity<ExceptionResponse> handleException(Throwable throwable) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;    // exception для работы с сущностью
        ExceptionResponse responseBody = new ExceptionResponse(status.value(), throwable.getMessage());
        return new ResponseEntity<>(responseBody,   // тело
                buildHeaders(), // заголовки (в нем укажем, что передаем json)
                status);
    }

    // ункция для задания заголовков в ответе
    private HttpHeaders buildHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
