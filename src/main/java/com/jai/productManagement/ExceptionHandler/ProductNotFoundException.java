package com.jai.productManagement.ExceptionHandler;


public class ProductNotFoundException extends RuntimeException{

	public ProductNotFoundException(String message) {
		
		super(message);

	}

}
