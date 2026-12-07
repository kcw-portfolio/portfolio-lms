package com.chonnam.clu.utils.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.BAD_REQUEST, reason = "param is Null")
public class NullParamException extends RuntimeException{

	@Override
	public String toString() {
		return "parameter is not be Null please check And retry Again";
	}
	
	
}
