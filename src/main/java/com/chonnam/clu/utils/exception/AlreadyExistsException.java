package com.chonnam.clu.utils.exception;

public class AlreadyExistsException extends Exception{

	@Override
	public String toString() {
		return "변경 작업이 진행중인 데이터가 존재합니다";
	}

	
	
}
