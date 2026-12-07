package com.chonnam.clu.program.services.Impl;

import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.UniversityRepository;
import com.chonnam.clu.program.services.UniversityService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.UncheckedIOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;


@Service
public class UniversityServiceImpl implements UniversityService {
	
	private final Logger LOG = LogManager.getLogger(UniversityServiceImpl.class);

	@Autowired
	private UniversityRepository universityRepository;

	@Override
	public University findBySeq(Long seq) {
		return universityRepository.findBySeq(seq);
	}

	@Override
	public Map<String, Object> findByIdOrNameOrUseClass(Specification<University> universitySpecification, Pageable pageable) {
		Page<University> universities = universityRepository.findAll(universitySpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", universities.getTotalElements());
		returnPageData.put("data", universities.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff) {
		T t = universityRepository.findAll(searchParam, parameters, staff);
		return t;
	}

	@Override
	public Boolean chkId (University university) {
		University originUniversity = findBySeq(university.getSeq());

		if (nonNull(originUniversity)) {
			if (originUniversity.getId().equalsIgnoreCase(university.getId())) {
				return false;
			} else
				return universityRepository.existsById(university.getId());
		} else {
			LOG.info("id univ seq 값 안들어옴");
			return universityRepository.existsById(university.getId());
		}
	}

	@Override
	public Boolean chkName (University university) {
		University originUniversity = findBySeq(university.getSeq());

		if (nonNull(originUniversity)) {
			if (originUniversity.getName().equalsIgnoreCase(university.getName())) {
				return false;
			} else {
				return universityRepository.existsByName(university.getName());
			}
		} else {
			LOG.info("name univ seq 값 안들어옴");
			return universityRepository.existsByName(university.getName());
		}
	}

	@Override
	public UniversityDto getOneById(String id) {
		University university =  universityRepository.findById(id);
		UniversityDto dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
				university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
				university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
				university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
		return dto;
	}	

	@Override
	public UniversityDto getOneBySeq(Long seq) {
		University university =  universityRepository.getOne(seq);
		UniversityDto dto = null;
		
		if(university!=null) {			
			dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
					university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
					university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
					university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public UniversityDto insert(University university) {
		university.setUseClass(1);
		university.setInserted(new Date());
		university = universityRepository.save(university);
		universityRepository.refresh(university);
		UniversityDto dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
				university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
				university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
				university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
		return dto;
	}
	
	@Override
	public UniversityDto update(String id, University university) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		University existing = universityRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(university, existing);
		// dynamic update end
		university =  universityRepository.save(existing);
		universityRepository.refresh(university);
		UniversityDto dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
				university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
				university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
				university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
		return dto;
	}
	
	@Override
	public UniversityDto update(University university) {
		UpdateUtil updateUtil = new UpdateUtil();
		University existing = universityRepository.getOne(university.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(university, existing);
		// dynamic update end
		university =  universityRepository.save(existing);
		universityRepository.refresh(university);
		UniversityDto dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
				university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
				university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
				university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
		return dto;
	}
	

	@Override
	public void delete(List<Long> seqList) {
		universityRepository.delete(seqList);
	}

	@Override
	public List<University> findAllUniversity() {
		return universityRepository.findAll();
	}
}
