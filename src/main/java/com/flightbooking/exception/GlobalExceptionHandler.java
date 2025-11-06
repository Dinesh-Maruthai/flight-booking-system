package com.flightbooking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.flightbooking.repository.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> idNotFoundException(IdNotFoundException exe)
	{
		
		ResponseStructure<String> response = new  ResponseStructure<String>();
		response.setData(exe.getMessage());
		response.setMessage("record you are searching is not found in database");
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(NoRecordFoundException.class)
	public ResponseEntity<ResponseStructure<String>> noRecordFoundException(NoRecordFoundException exe)
	{
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setData(exe.getMessage());
		response.setMessage("Record Not Found!!!");
		response.setStatusCode(HttpStatus.NO_CONTENT.value());
		
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NO_CONTENT);
	}

}
