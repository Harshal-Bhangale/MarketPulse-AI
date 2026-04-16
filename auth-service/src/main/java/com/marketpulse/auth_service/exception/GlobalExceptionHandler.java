package com.marketpulse.auth_service.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.HttpStatus;
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handle(AuthException ex) {
        return ex.getMessage();
    }
}











/*
1. Throw Exception
2. Custom Exception
3. Global Handler
4. Handle with @ExceptionHandler
5. Return Structured response


@RestControllerAdvice -> Global expection handler for entire application.
    Combines --> @ControllerAdvice + @ResponseBody
   Returns JSON Directly.

@ControllerAdvice --> Same as @RestControllerAdvice but
    Does not return JSON Automatically.
    Used in MVC apps

@ExceptionHandler --> Handles specific exception
    Is AuthException occurs -> Call this method.

@ResponseStatus --> Set HTTP Status for exception
    Automatically returns : 404 NOT FOUND

@Valid --> Used for Validation
    If validation fails : Throws MethodArugmentNotValidException

@NotNull, @Size. etc (Validation Annotations) --> Used inside DTO
    Invalid --> Exception triggerd.

How they work together

DTO (@Valid)
    |
Validation fails --> Exception
    |
@ExceptionHandler
    |
@RestControllerAdvice
    |
Response (JSON + Status)

 */