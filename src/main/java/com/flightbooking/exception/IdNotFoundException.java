package com.flightbooking.exception;

import org.springframework.stereotype.Component;


public class IdNotFoundException extends RuntimeException {

	public IdNotFoundException(String message)
	{
		super(message);
	}
}
