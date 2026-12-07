package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.chonnam.clu.file.models.PDSPrivateFile;
import com.chonnam.clu.file.services.impl.PDSPrivateFileServiceImpl;
import com.chonnam.clu.program.dto.PDSPrivateDto;
import com.chonnam.clu.program.models.PDSPrivate;
import com.chonnam.clu.program.repositories.PDSPrivateRepository;
import com.chonnam.clu.program.services.PDSPrivateService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class PDSPrivateServiceImpl implements PDSPrivateService {
	
	private final Logger LOG = LogManager.getLogger(PDSPrivateServiceImpl.class);

	@Autowired
	private PDSPrivateRepository pDSPrivateRepository;

	@Autowired
	PDSPrivateFileServiceImpl pDSPrivateFileServiceImpl; 

	@Override
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<PDSPrivate> pdsPrivateSpecification, Pageable pageable) {
		Page<PDSPrivate> pdsPrivates = pDSPrivateRepository.findAll(pdsPrivateSpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", pdsPrivates.getTotalElements());
		returnPageData.put("data", pdsPrivates.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = pDSPrivateRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public PDSPrivateDto getOneById(String id) {
		PDSPrivate pDSPrivate =  pDSPrivateRepository.findById(id);
		PDSPrivateDto dto = new PDSPrivateDto(pDSPrivate.getSeq(), pDSPrivate.getId(), pDSPrivate.getName(),
				pDSPrivate.getNameEn(), pDSPrivate.getTitle(), pDSPrivate.getBodyType(),pDSPrivate.getBody(), 
				pDSPrivate.getWriter(), pDSPrivate.getNote(),
				pDSPrivate.getUseClass(), pDSPrivate.getInserted(), pDSPrivate.getInsertedId(), pDSPrivate.getInsertedIp(),
				pDSPrivate.getUpdated(), pDSPrivate.getUpdatedId(), pDSPrivate.getUpdatedIp(), pDSPrivate.getPDSPrivateFiles());
		return dto;
	}
	


	@Override
	public PDSPrivateDto getOneBySeq(Long seq) {
		PDSPrivate pDSPrivate =  pDSPrivateRepository.getOne(seq);
		PDSPrivateDto dto = null;
		
		if(pDSPrivate!=null) {			
			dto = new PDSPrivateDto(pDSPrivate.getSeq(), pDSPrivate.getId(), pDSPrivate.getName(),
					pDSPrivate.getNameEn(), pDSPrivate.getTitle(), pDSPrivate.getBodyType(),pDSPrivate.getBody(), 
					pDSPrivate.getWriter(), pDSPrivate.getNote(),
					pDSPrivate.getUseClass(), pDSPrivate.getInserted(), pDSPrivate.getInsertedId(), pDSPrivate.getInsertedIp(),
					pDSPrivate.getUpdated(), pDSPrivate.getUpdatedId(), pDSPrivate.getUpdatedIp(), pDSPrivate.getPDSPrivateFiles());
		}
		
		return dto;
	}
	
	@Override
	public PDSPrivateDto insert(PDSPrivate pDSPrivate) {
		pDSPrivate.setUseClass(1);
		pDSPrivate.setInserted(new Date());
		pDSPrivate = pDSPrivateRepository.save(pDSPrivate);
		pDSPrivateRepository.refresh(pDSPrivate);
		PDSPrivateDto dto = new PDSPrivateDto(pDSPrivate.getSeq(), pDSPrivate.getId(), pDSPrivate.getName(),
				pDSPrivate.getNameEn(), pDSPrivate.getTitle(), pDSPrivate.getBodyType(),pDSPrivate.getBody(), 
				pDSPrivate.getWriter(), pDSPrivate.getNote(),
				pDSPrivate.getUseClass(), pDSPrivate.getInserted(), pDSPrivate.getInsertedId(), pDSPrivate.getInsertedIp(),
				pDSPrivate.getUpdated(), pDSPrivate.getUpdatedId(), pDSPrivate.getUpdatedIp(), pDSPrivate.getPDSPrivateFiles());
		return dto;
	}

	
	@Override
	public PDSPrivateDto update(PDSPrivate pDSPrivate) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPrivate existing = pDSPrivateRepository.getOne(pDSPrivate.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(pDSPrivate, existing);
		// dynamic update end
		pDSPrivate =  pDSPrivateRepository.save(existing);
		pDSPrivateRepository.refresh(pDSPrivate);
		PDSPrivateDto dto = new PDSPrivateDto(pDSPrivate.getSeq(), pDSPrivate.getId(), pDSPrivate.getName(),
				pDSPrivate.getNameEn(), pDSPrivate.getTitle(), pDSPrivate.getBodyType(),pDSPrivate.getBody(), 
				pDSPrivate.getWriter(), pDSPrivate.getNote(),
				pDSPrivate.getUseClass(), pDSPrivate.getInserted(), pDSPrivate.getInsertedId(), pDSPrivate.getInsertedIp(),
				pDSPrivate.getUpdated(), pDSPrivate.getUpdatedId(), pDSPrivate.getUpdatedIp(), pDSPrivate.getPDSPrivateFiles());
		return dto;
	}

	@Override
	public PDSPrivateDto update(String id, PDSPrivate pDSPrivate) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPrivate existing = pDSPrivateRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(pDSPrivate, existing);
		// dynamic update end
		pDSPrivate =  pDSPrivateRepository.save(existing);
		pDSPrivateRepository.refresh(pDSPrivate);
		PDSPrivateDto dto = new PDSPrivateDto(pDSPrivate.getSeq(), pDSPrivate.getId(), pDSPrivate.getName(),
				pDSPrivate.getNameEn(), pDSPrivate.getTitle(), pDSPrivate.getBodyType(),pDSPrivate.getBody(), 
				pDSPrivate.getWriter(), pDSPrivate.getNote(),
				pDSPrivate.getUseClass(), pDSPrivate.getInserted(), pDSPrivate.getInsertedId(), pDSPrivate.getInsertedIp(),
				pDSPrivate.getUpdated(), pDSPrivate.getUpdatedId(), pDSPrivate.getUpdatedIp(), pDSPrivate.getPDSPrivateFiles());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		
		//pDSPrivateRepository.delete(seqList);
		
		for (Long seq : seqList) {
			List<Long> pDSPrivateFileSeqList = new ArrayList<Long>();
			PDSPrivate pDSPrivate = pDSPrivateRepository.findBySeq(seq);
			List<PDSPrivateFile> pDSPrivateFileList = pDSPrivate.getPDSPrivateFiles();
			
			for (PDSPrivateFile pDSPrivateFile : pDSPrivateFileList) {				
				pDSPrivateFileSeqList.add(pDSPrivateFile.getSeq());
			}
			//PDSPrivateFile 객체 먼저 삭제
			pDSPrivateFileServiceImpl.delete(pDSPrivateFileSeqList);
			
			//PDSPrivate 자료 삭제
			pDSPrivateRepository.delete(seq);			
		}
	}

	@Override
	public void countUpdate(Long seq) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPrivate pDSPrivate = pDSPrivateRepository.findBySeq(seq);
		PDSPrivate existing = pDSPrivateRepository.findBySeq(seq);
		pDSPrivate.setBodyType(existing.getBodyType() + 1);
		updateUtil.copyNonNullProperties(pDSPrivate, existing);
		// dynamic update end
		pDSPrivate =  pDSPrivateRepository.save(existing);
		pDSPrivateRepository.refresh(pDSPrivate);
	}
	
}
