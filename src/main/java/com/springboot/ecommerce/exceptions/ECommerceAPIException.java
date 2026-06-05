package com.springboot.ecommerce.exceptions;

public class ECommerceAPIException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;
	
	public ECommerceAPIException(String message) {
		super(message);
	}
	
}
