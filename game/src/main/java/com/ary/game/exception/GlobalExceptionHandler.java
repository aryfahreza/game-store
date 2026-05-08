package com.ary.game.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(DataNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleDataNotFound(
	        DataNotFoundException ex
	) {

	    ErrorResponse error = new ErrorResponse(
	            ex.getMessage(),
	            HttpStatus.NOT_FOUND.value(),
	            LocalDateTime.now()
	    );

	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
}
