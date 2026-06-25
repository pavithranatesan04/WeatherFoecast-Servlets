package com.wipro.weather.util;
import java.util.*;
public class InvalidInputException extends Exception {
	public InvalidInputException() {
		super();
	}
	public InvalidInputException(String message) {
		super(message);
	}
    @Override
    public String toString() {
    	return "INVALID INPUT" ;
    }

}
