package com.action.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.action.serviceImpl.UserServiceImpl;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);
	@ExceptionHandler( UserNotFoundException.class)
	 public ResponseEntity<String> handleResourceNotFound( UserNotFoundException ex) {
		logger.error(ex.getMessage());
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

}
