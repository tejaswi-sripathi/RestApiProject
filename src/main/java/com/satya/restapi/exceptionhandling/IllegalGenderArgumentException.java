package com.satya.restapi.exceptionhandling;

public class IllegalGenderArgumentException extends RuntimeException {
     public IllegalGenderArgumentException(String message)
     {
    	 super(message);
     }
}
