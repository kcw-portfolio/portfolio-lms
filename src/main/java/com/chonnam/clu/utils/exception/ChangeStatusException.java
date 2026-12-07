package com.chonnam.clu.utils.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value  =HttpStatus.BAD_REQUEST, reason = "프로그램 변경 상태를 확인해주세요.")
public class ChangeStatusException extends RuntimeException{

	@Override
	public String toString() {
		
		return "프로그램 변경 상태를 확인해주세요.";
	}
	

	
}


