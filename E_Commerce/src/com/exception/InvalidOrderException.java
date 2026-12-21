package com.exception;

public class InvalidOrderException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidOrderException(String msg) {
		super(msg);
	}
  
}
