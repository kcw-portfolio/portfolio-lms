package com.chonnam.clu.scheduler;

import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.chonnam.clu.program.controllers.AnnualController;
import com.chonnam.clu.program.services.ProgramService;

@Component
public class Scheduler {

	private final Logger LOG = LogManager.getLogger(Scheduler.class);
	
	@Autowired
	ProgramService programService;
	
	/*
	 * 온라인신청 자료 사전모집일시 도달시 상태 마감으로 변경
	 */
//	@Scheduled(fixedDelay = 60000) 
//	@Scheduled(cron = "0/1 * * * * ?")	//매1초 실행
	@Scheduled(cron = "0 0/1 * * * ?")	//매1분(정분) 실행	
	private void updateProgramStatus() {
		try {			
			LOG.debug("updateProgramState : "+ new Date().toGMTString());			
			programService.updateStatus(new Date());
		} catch (Exception E) {
			E.printStackTrace();
		}
	}	
}
