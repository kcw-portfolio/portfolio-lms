package com.chonnam.clu.program.services.Impl;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.AuthLevelDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.AuthLevelRepository;
import com.chonnam.clu.program.services.AuthLevelService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class AuthLevelServiceImpl implements AuthLevelService {
	
	private final Logger LOG = LogManager.getLogger(AuthLevelService.class);

	@Autowired
	private AuthLevelRepository authLevelRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = authLevelRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public AuthLevelDto getOneById(String id) {
		AuthLevel authLevel =  authLevelRepository.findById(id);
		AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
				authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
				authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
				authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
		return dto;
	}
	


	@Override
	public AuthLevelDto getOneBySeq(Long seq) {
		AuthLevel authLevel =  authLevelRepository.getOne(seq);
		AuthLevelDto dto = null;
		
		if(authLevel!=null) {			
			dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
					authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
					authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
					authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
		}
		
		return dto;
	}


	@Override
	public AuthLevelDto insert(AuthLevel authLevel) {
		authLevel.setUseClass(1);
		authLevel.setInserted(new Date());
		authLevel = authLevelRepository.save(authLevel);
		authLevelRepository.refresh(authLevel);
		AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
				authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
				authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
				authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
		return dto;
	}

	
	@Override
	public AuthLevelDto update(AuthLevel authLevel) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		AuthLevel existing = authLevelRepository.getOne(authLevel.getId());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(authLevel, existing);
		// dynamic update end
		authLevel =  authLevelRepository.save(existing);
		authLevelRepository.refresh(authLevel);
		AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
				authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
				authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
				authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
		return dto;
	}

	@Override
	public AuthLevelDto update(String id, AuthLevel authLevel) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		AuthLevel existing = authLevelRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(authLevel, existing);
		// dynamic update end
		authLevel =  authLevelRepository.save(existing);
		authLevelRepository.refresh(authLevel);
		AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
				authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
				authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
				authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		authLevelRepository.delete(seqList);
	}

	@Override
	public List<AuthLevel> getAuthLevels() {

		Long [] seqArr = {1L,999L};
		List<Long> seqList = Arrays.asList(seqArr);
		return authLevelRepository.findByIdNotInOrderByIdAsc(seqList);
}


	@Override
	public AuthLevel findById(Long seq) {
		return authLevelRepository.findById(seq).orElse(null);
	}
}
