package com.marketpulse.feedback_service.exception;

import java.util.Map;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public Map<String, String> handle(RuntimeException ex) {
		return Map.of("error", ex.getMessage());
	}
}

//@RestControllerAdvice
//public class GlobalExceptionHandler {
// 
//    @ExceptionHandler(RuntimeException.class)
//    public Map<String, String> handle(RuntimeException ex) {
// 
//        Map<String, String> error = new HashMap<>();
//        error.put("error", ex.getMessage());
// 
//        return error;
//    }
//}