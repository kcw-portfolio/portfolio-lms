package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.FunctionDto;
import com.chonnam.clu.program.models.Function;
import com.chonnam.clu.program.repositories.FunctionRepository;
import com.chonnam.clu.program.services.FunctionService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class FunctionServiceImpl implements FunctionService {
	
	private final Logger LOG = LogManager.getLogger(FunctionService.class);

	@Autowired
	private FunctionRepository functionRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = functionRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public FunctionDto getOneById(String id) {
		Function function =  functionRepository.findById(id);
		FunctionDto dto = new FunctionDto(function.getSeq(), function.getId(), function.getName(),
				function.getNameEn(), function.getNote(),
				function.getUseClass(), function.getInserted(), function.getInsertedId(),
				function.getInsertedIp(), function.getUpdated(), function.getUpdatedId(),
				function.getUpdatedIp());
		return dto;
	}
	


	@Override
	public FunctionDto getOneBySeq(Long seq) {
		Function function =  functionRepository.getOne(seq);
		FunctionDto dto = null;
		
		if(function!=null) {			
			dto = new FunctionDto(function.getSeq(), function.getId(), function.getName(),
					function.getNameEn(), function.getNote(),
					function.getUseClass(), function.getInserted(), function.getInsertedId(),
					function.getInsertedIp(), function.getUpdated(), function.getUpdatedId(),
					function.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public FunctionDto insert(Function function) {
		function.setUseClass(1);
		function.setInserted(new Date());		
		function = functionRepository.save(function);
		functionRepository.refresh(function);
		FunctionDto dto = new FunctionDto(function.getSeq(), function.getId(), function.getName(),
				function.getNameEn(), function.getNote(),
				function.getUseClass(), function.getInserted(), function.getInsertedId(),
				function.getInsertedIp(), function.getUpdated(), function.getUpdatedId(),
				function.getUpdatedIp());
		return dto;
	}

	
	@Override
	public FunctionDto update(Function function) {
		UpdateUtil updateUtil = new UpdateUtil();		
		// dynamic update start
		Function existing = functionRepository.getOne(function.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(function, existing);
		// dynamic update end
		function =  functionRepository.save(existing);
		functionRepository.refresh(function);
		FunctionDto dto = new FunctionDto(function.getSeq(), function.getId(), function.getName(),
				function.getNameEn(), function.getNote(),
				function.getUseClass(), function.getInserted(), function.getInsertedId(),
				function.getInsertedIp(), function.getUpdated(), function.getUpdatedId(),
				function.getUpdatedIp());
		return dto;
	}

	@Override
	public FunctionDto update(String id, Function function) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Function existing = functionRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(function, existing);
		// dynamic update end
		function =  functionRepository.save(existing);
		functionRepository.refresh(function);
		FunctionDto dto = new FunctionDto(function.getSeq(), function.getId(), function.getName(),
				function.getNameEn(), function.getNote(),
				function.getUseClass(), function.getInserted(), function.getInsertedId(),
				function.getInsertedIp(), function.getUpdated(), function.getUpdatedId(),
				function.getUpdatedIp());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		functionRepository.delete(seqList);
	}

}
