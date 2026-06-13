package com.spring.couriorAndShipment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.spring.couriorAndShipment.dto.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	@ExceptionHandler(NoRecordException.class)
	public ResponseEntity<ResponseStructure<String>> handleNoRecordException(NoRecordException e){

	    ResponseStructure<String> res = new ResponseStructure<>();
	    res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    res.setMessage(e.getMessage());
	    res.setData(null);

	    return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	}

}
