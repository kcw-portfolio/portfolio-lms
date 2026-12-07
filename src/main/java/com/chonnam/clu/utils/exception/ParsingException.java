package com.chonnam.clu.utils.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST,reason="Object Parsing Exception")
public class ParsingException extends RuntimeException{

	@Override
	public String toString() {
		return "Object Parsing Exception";
	}
}
