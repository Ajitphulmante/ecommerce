package com.sample.ecommerce.exception;

import org.springframework.stereotype.Component;

@Component
public class ResourceNotFoundException extends RuntimeException{
      
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String table;
	String column;
	int value;
	
	public ResourceNotFoundException() {
	}
	
	public ResourceNotFoundException(String table, String column,int value) {
		super(String.format("%s not fouund for %s : %d",table,column,value));
		this.table = table;
		this.column = column;
		this.value = value;
	}
	
	
	
}
