package com.jsp.productapi.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(NoResourceFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handle(NoResourceFoundException e) {
		Map<String, Object> response = Map.of("error", "You have Entered Wrong URL");
		return response;
	}

	@ExceptionHandler(DataNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handle(DataNotFoundException e) {
		Map<String, Object> response = Map.of("error", e.getMessage());
		return response;
	}
	
	@ExceptionHandler(DataExistsException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public Map<String, Object> handle(DataExistsException e) {
		Map<String, Object> response = Map.of("error", e.getMessage());
		return response;
	}
}
