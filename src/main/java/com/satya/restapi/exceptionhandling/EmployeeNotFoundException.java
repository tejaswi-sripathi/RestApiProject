package com.satya.restapi.exceptionhandling;

public class EmployeeNotFoundException extends RuntimeException {
public EmployeeNotFoundException(String message)
{
	super(message);
}
}
