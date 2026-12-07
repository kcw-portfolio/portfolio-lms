package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.SystemDto;
import com.chonnam.clu.program.models.System;
import com.chonnam.clu.program.repositories.SystemRepository;
import com.chonnam.clu.program.services.SystemService;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class SystemServiceImpl implements SystemService {
	
	private final Logger LOG = LogManager.getLogger(SystemService.class);

	@Autowired
	private SystemRepository systemRepository;

	@Override
	public SystemDto getOneBySeq(Long seq) {
		System system =  systemRepository.getOne(seq);
		SystemDto dto = null;
		
		if (system != null) {
			dto = new SystemDto(system.getSeq(), system.getId(), system.getName(), system.getNameEn(),
					system.getBusinessName(), system.getBusinessNameEn(), system.getBusinessManagerName(),
					system.getBusinessManagerNameEn(), system.getBusinessManagerImage(),
					system.getBusinessTeamSignImage(), system.getPhone(), system.getFax(), system.getEmail(),
					system.getZipCode(), system.getAddress(), system.getBusinessStartDate(),
					system.getBusinessEndDate(), system.getKey(), system.getSuperKey(), system.getDescription(),
					new Date(), system.getNote(), system.getUseClass(), system.getInserted(), system.getInsertedId(),
					system.getInsertedIp(), system.getUpdated(), system.getUpdatedId(), system.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public SystemDto insert(System system) {
		system.setUseClass(1);
		system.setInserted(new Date());		
		system = systemRepository.save(system);
		systemRepository.refresh(system);
		SystemDto dto = new SystemDto(system.getSeq(), system.getId(), system.getName(), system.getNameEn(),
				system.getBusinessName(), system.getBusinessNameEn(), system.getBusinessManagerName(),
				system.getBusinessManagerNameEn(), system.getBusinessManagerImage(),
				system.getBusinessTeamSignImage(), system.getPhone(), system.getFax(), system.getEmail(),
				system.getZipCode(), system.getAddress(), system.getBusinessStartDate(),
				system.getBusinessEndDate(), system.getKey(), system.getSuperKey(), system.getDescription(),
				new Date(), system.getNote(), system.getUseClass(), system.getInserted(), system.getInsertedId(),
				system.getInsertedIp(), system.getUpdated(), system.getUpdatedId(), system.getUpdatedIp());
		return dto;
	}

	
	@Override
	public SystemDto update(System system) {
		UpdateUtil updateUtil = new UpdateUtil();		
		// dynamic update start
		System existing = systemRepository.getOne(system.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(system, existing);
		// dynamic update end
		system =  systemRepository.save(existing);
		systemRepository.refresh(system);
		SystemDto dto = new SystemDto(system.getSeq(), system.getId(), system.getName(), system.getNameEn(),
				system.getBusinessName(), system.getBusinessNameEn(), system.getBusinessManagerName(),
				system.getBusinessManagerNameEn(), system.getBusinessManagerImage(),
				system.getBusinessTeamSignImage(), system.getPhone(), system.getFax(), system.getEmail(),
				system.getZipCode(), system.getAddress(), system.getBusinessStartDate(),
				system.getBusinessEndDate(), system.getKey(), system.getSuperKey(), system.getDescription(),
				new Date(), system.getNote(), system.getUseClass(), system.getInserted(), system.getInsertedId(),
				system.getInsertedIp(), system.getUpdated(), system.getUpdatedId(), system.getUpdatedIp());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		systemRepository.delete(seqList);
	}

}
