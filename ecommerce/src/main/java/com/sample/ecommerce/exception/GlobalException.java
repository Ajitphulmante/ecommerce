package com.sample.ecommerce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	  @ExceptionHandler(ResourceNotFoundException.class)
	  public ResponseEntity<String> handleNotFoundException(ResourceNotFoundException ex){
		    
		  return new ResponseEntity<String>("Resource not Found", HttpStatus.NOT_FOUND);
		  }
	  
	  @ExceptionHandler(APIException.class)
	  public ResponseEntity<String> ApiException(APIException ex){
		    
		  return new ResponseEntity<String>("Exception", HttpStatus.NOT_FOUND);
		  }
		  
	  
}
