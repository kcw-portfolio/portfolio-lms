package com.chonnam.clu.program.services.Impl;

import org.springframework.stereotype.Component;

import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.program.services.HistoryStatusService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HistoryChangeFactory {

	private final ChangeAcceptService acceptService;
	private final ChangeRejectService rejectService;
	private final ChangeAllowService allowSerivce;
	private final ChangeDenyService denyService;
	

	public HistoryStatusService getTypes(ChangeStatus changeStatus) {
		
		HistoryStatusService historyStatusService=null;
		
		switch(changeStatus) {
		
		case CHANGE_ACCEPT: // 변경 승인시 사용될 서비스
			historyStatusService = acceptService;
			break;
		case CHANGE_REJECT: // 변경 미승인시 사용될 서비스
			historyStatusService = rejectService;
			break;
		case CHANGE_ALLOW:// 변경  접수시 사용될 서비스
			historyStatusService = allowSerivce;
			break;
		case CHANGE_DENY:// 변경  반려시 사용될 서비스
			historyStatusService = denyService;
			break;
		default:
			break;
		}
		return historyStatusService;	
	}
	
	
}
