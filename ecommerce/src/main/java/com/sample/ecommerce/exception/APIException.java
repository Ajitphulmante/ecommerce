package com.sample.ecommerce.exception;

import org.springframework.stereotype.Component;

@Component
public class APIException extends RuntimeException {

	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String msg;
	
	

	public APIException() {
		super();
	}



	public APIException(String msg) {
		super(msg);
		this.msg = msg;
	}
	 
	 
}
