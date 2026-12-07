package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.AnnualDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.services.AnnualService;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class AnnualServiceImpl implements AnnualService {
	
	private final Logger LOG = LogManager.getLogger(AnnualService.class);

	@Autowired
	private AnnualRepository annualRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = annualRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public AnnualDto getOneById(String id) {
		Annual annual =  annualRepository.findById(id);
		AnnualDto dto = new AnnualDto(annual.getSeq(), annual.getId(), annual.getName(), 
				annual.getNameEn(), annual.getStartDate(), annual.getEndDate(), annual.getNote(),
				annual.getUseClass(), annual.getInserted(), annual.getInsertedId(), annual.getInsertedIp(),
				annual.getUpdated(), annual.getUpdatedId(), annual.getUpdatedIp());
		return dto;
	}
	


	@Override
	public AnnualDto getOneBySeq(Long seq) {
		Annual annual =  annualRepository.getOne(seq);
		AnnualDto dto = null;
		
		if(annual!=null) {			
			dto = new AnnualDto(annual.getSeq(), annual.getId(), annual.getName(), 
					annual.getNameEn(), annual.getStartDate(), annual.getEndDate(), annual.getNote(),
					annual.getUseClass(), annual.getInserted(), annual.getInsertedId(), annual.getInsertedIp(),
					annual.getUpdated(), annual.getUpdatedId(), annual.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public AnnualDto insert(Annual annual) {
		annual.setUseClass(1);
		annual.setInserted(new Date());
		
		if(annual.getStartDate() != null) {			
			annual.setStartDate(DateUtils.convertGMTTime(annual.getStartDate(),0));
		}
		if(annual.getEndDate() != null) {
			annual.setEndDate(DateUtils.convertGMTTime(annual.getEndDate(),1));				
		}
		
		annual = annualRepository.save(annual);
		annualRepository.refresh(annual);
		AnnualDto dto = new AnnualDto(annual.getSeq(), annual.getId(), annual.getName(), 
				annual.getNameEn(), annual.getStartDate(), annual.getEndDate(),  annual.getNote(),
				annual.getUseClass(), annual.getInserted(), annual.getInsertedId(), annual.getInsertedIp(),
				annual.getUpdated(), annual.getUpdatedId(), annual.getUpdatedIp());
		return dto;
	}

	
	@Override
	public AnnualDto update(Annual annual) {
		UpdateUtil updateUtil = new UpdateUtil();
		if(annual.getStartDate() != null) {			
			annual.setStartDate(DateUtils.convertGMTTime(annual.getStartDate(),0));
		}
		if(annual.getEndDate() != null) {
			annual.setEndDate(DateUtils.convertGMTTime(annual.getEndDate(),1));				
		}
		// dynamic update start
		Annual existing = annualRepository.getOne(annual.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(annual, existing);
		// dynamic update end
		annual =  annualRepository.save(existing);
		annualRepository.refresh(annual);
		AnnualDto dto = new AnnualDto(annual.getSeq(), annual.getId(), annual.getName(), 
				annual.getNameEn(), annual.getStartDate(), annual.getEndDate(), annual.getNote(),
				annual.getUseClass(), annual.getInserted(), annual.getInsertedId(), annual.getInsertedIp(),
				annual.getUpdated(), annual.getUpdatedId(), annual.getUpdatedIp());
		return dto;
	}

	@Override
	public AnnualDto update(String id, Annual annual) {
		UpdateUtil updateUtil = new UpdateUtil();
		if(annual.getStartDate() != null) {			
			annual.setStartDate(DateUtils.convertGMTTime(annual.getStartDate(),0));
		}
		if(annual.getEndDate() != null) {
			annual.setEndDate(DateUtils.convertGMTTime(annual.getEndDate(),1));				
		}
		// dynamic update start
		Annual existing = annualRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(annual, existing);
		// dynamic update end
		annual =  annualRepository.save(existing);
		annualRepository.refresh(annual);
		AnnualDto dto = new AnnualDto(annual.getSeq(), annual.getId(), annual.getName(), 
				annual.getNameEn(), annual.getStartDate(), annual.getEndDate(), annual.getNote(),
				annual.getUseClass(), annual.getInserted(), annual.getInsertedId(), annual.getInsertedIp(),
				annual.getUpdated(), annual.getUpdatedId(), annual.getUpdatedIp());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		annualRepository.delete(seqList);
	}


	@Override
	public Annual findById(Long id) {
		return annualRepository.findById(id).orElse(null);
	}
}
