package com.chonnam.clu.program.enums;

import java.util.HashMap;
import java.util.Map;

public enum ChangeStatus {
	
	CHANGE_REQUEST(2,"변경 요청"),
	CHANGE_ACCEPT(3,"변경 승인"),
	CHANGE_REJECT(4,"변경 미승인"),
	CHANGE_ALLOW(5,"변경 접수"),
	CHANGE_DENY(6,"변경 반려");
	
	
	private int status;
	private String name;
	
	private ChangeStatus(int status,String name) {
		this.status = status;
		this.name = name;
	}
	
	private ChangeStatus(int status) {
		this.status  = status;
	}
	
	public Integer getStatus() {
		return this.status;
	}
	
	public String getName() {
		return this.name;
	}
	
	
	public Map<String,Object> getMaps(){
		Map<String,Object> maps = new HashMap<String,Object>();
		maps.put("status",this.status);
		maps.put("name",this.name);
		return maps;
		
	}
	
	public static ChangeStatus getStatusType(Integer i) {
		
		ChangeStatus status = null;
		switch(i) {
		case 2:
			 status = ChangeStatus.CHANGE_REQUEST;
			 break;
		case 3:
			 status = ChangeStatus.CHANGE_ACCEPT;
			 break;
		case 4:
			 status =  ChangeStatus.CHANGE_REJECT;
			 break;
		case 5:
			 status =  ChangeStatus.CHANGE_ALLOW;
			 break;
		case 6:
			 status =  ChangeStatus.CHANGE_DENY;
			 break;
		}
		return status;
		
	}
	
	public static ChangeStatus allowStatus() {
		
		return ChangeStatus.getStatusType(5);
		
	}
	
	
}
