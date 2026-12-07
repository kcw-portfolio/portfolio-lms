package com.chonnam.clu.utils.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value  =HttpStatus.BAD_REQUEST, reason = "Not Founded Data in DataBase")
public class NotFoundElementException extends RuntimeException{

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Not Founded Entity in DataBase";
	}

	
	
	
	
}
