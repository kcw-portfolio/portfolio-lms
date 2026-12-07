package com.chonnam.clu.program.services.Impl;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.JobLogDto;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.repositories.JobLogRepository;
import com.chonnam.clu.program.services.JobLogService;
import com.chonnam.clu.utils.SearchParam;

@Service
public class JobLogServiceImpl implements JobLogService {
	
	private final Logger LOG = LogManager.getLogger(JobLogServiceImpl.class);

	@Autowired
	private JobLogRepository jobLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = jobLogRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public JobLogDto getOneBySeq(Long seq) {
		JobLog jobLog =  jobLogRepository.findBySeq(seq);
		JobLogDto dto = null;
				
		if(jobLog!=null) {			
			dto = new JobLogDto(jobLog.getSeq(), jobLog.getTableName(), jobLog.getJobKind(),
					jobLog.getJsonLogData(), jobLog.getLogData(), jobLog.getInserted(), jobLog.getInsertedId(),
					jobLog.getInsertedIp());
		}
		
		return dto;
	}
}
