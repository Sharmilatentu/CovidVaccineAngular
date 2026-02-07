package com.capgemini.advice;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.capgemini.dto.ApiError;


@RestControllerAdvice
public class GlobalExceptionHandlerAdvice {

	@ExceptionHandler 
	public ResponseEntity<ApiError> handle(Exception exception) {
    ApiError error= new ApiError();
    error.setMsg(exception.getMessage());
//    return new ResponseEntity(error,HttpStatus.NOT_FOUND);
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
}
