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

import com.chonnam.clu.file.models.PDSPublicFile;
import com.chonnam.clu.file.services.impl.PDSPublicFileServiceImpl;
import com.chonnam.clu.program.dto.PDSPublicDto;
import com.chonnam.clu.program.models.PDSPublic;
import com.chonnam.clu.program.repositories.PDSPublicRepository;
import com.chonnam.clu.program.services.PDSPublicService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class PDSPublicServiceImpl implements PDSPublicService {
	
	private final Logger LOG = LogManager.getLogger(PDSPublicServiceImpl.class);

	@Autowired
	private PDSPublicRepository pDSPublicRepository;

	@Autowired
	PDSPublicFileServiceImpl pDSPublicFileServiceImpl; 

	@Override
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<PDSPublic> pdsPublicSpecification, Pageable pageable) {
		Page<PDSPublic> pdsPublics = pDSPublicRepository.findAll(pdsPublicSpecification, pageable);
		Map<String, Object> returnPageDatas = new HashMap<>();

		returnPageDatas.put("total", pdsPublics.getTotalElements());
		returnPageDatas.put("data", pdsPublics.getContent());

		return returnPageDatas;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = pDSPublicRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public PDSPublicDto getOneById(String id) {
		PDSPublic pDSPublic =  pDSPublicRepository.findById(id);
		PDSPublicDto dto = new PDSPublicDto(pDSPublic.getSeq(), pDSPublic.getId(), pDSPublic.getName(),
				pDSPublic.getNameEn(), pDSPublic.getTitle(), pDSPublic.getBodyType(),pDSPublic.getBody(), 
				pDSPublic.getWriter(), pDSPublic.getNote(),
				pDSPublic.getUseClass(), pDSPublic.getInserted(), pDSPublic.getInsertedId(), pDSPublic.getInsertedIp(),
				pDSPublic.getUpdated(), pDSPublic.getUpdatedId(), pDSPublic.getUpdatedIp(), pDSPublic.getPDSPublicFiles());
		return dto;
	}
	


	@Override
	public PDSPublicDto getOneBySeq(Long seq) {
		PDSPublic pDSPublic =  pDSPublicRepository.getOne(seq);
		PDSPublicDto dto = null;
		
		if(pDSPublic!=null) {			
			dto = new PDSPublicDto(pDSPublic.getSeq(), pDSPublic.getId(), pDSPublic.getName(),
					pDSPublic.getNameEn(), pDSPublic.getTitle(), pDSPublic.getBodyType(),pDSPublic.getBody(), 
					pDSPublic.getWriter(), pDSPublic.getNote(),
					pDSPublic.getUseClass(), pDSPublic.getInserted(), pDSPublic.getInsertedId(), pDSPublic.getInsertedIp(),
					pDSPublic.getUpdated(), pDSPublic.getUpdatedId(), pDSPublic.getUpdatedIp(), pDSPublic.getPDSPublicFiles());
		}
		
		return dto;
	}
	
	@Override
	public PDSPublicDto insert(PDSPublic pDSPublic) {
		pDSPublic.setUseClass(1);
		pDSPublic.setInserted(new Date());
		pDSPublic = pDSPublicRepository.save(pDSPublic);
		pDSPublicRepository.refresh(pDSPublic);
		PDSPublicDto dto = new PDSPublicDto(pDSPublic.getSeq(), pDSPublic.getId(), pDSPublic.getName(),
				pDSPublic.getNameEn(), pDSPublic.getTitle(), pDSPublic.getBodyType(),pDSPublic.getBody(), 
				pDSPublic.getWriter(), pDSPublic.getNote(),
				pDSPublic.getUseClass(), pDSPublic.getInserted(), pDSPublic.getInsertedId(), pDSPublic.getInsertedIp(),
				pDSPublic.getUpdated(), pDSPublic.getUpdatedId(), pDSPublic.getUpdatedIp(), pDSPublic.getPDSPublicFiles());
		return dto;
	}

	
	@Override
	public PDSPublicDto update(PDSPublic pDSPublic) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPublic existing = pDSPublicRepository.getOne(pDSPublic.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(pDSPublic, existing);
		// dynamic update end
		pDSPublic =  pDSPublicRepository.save(existing);
		pDSPublicRepository.refresh(pDSPublic);
		PDSPublicDto dto = new PDSPublicDto(pDSPublic.getSeq(), pDSPublic.getId(), pDSPublic.getName(),
				pDSPublic.getNameEn(), pDSPublic.getTitle(), pDSPublic.getBodyType(),pDSPublic.getBody(), 
				pDSPublic.getWriter(), pDSPublic.getNote(),
				pDSPublic.getUseClass(), pDSPublic.getInserted(), pDSPublic.getInsertedId(), pDSPublic.getInsertedIp(),
				pDSPublic.getUpdated(), pDSPublic.getUpdatedId(), pDSPublic.getUpdatedIp(), pDSPublic.getPDSPublicFiles());
		return dto;
	}

	@Override
	public PDSPublicDto update(String id, PDSPublic pDSPublic) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPublic existing = pDSPublicRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(pDSPublic, existing);
		// dynamic update end
		pDSPublic =  pDSPublicRepository.save(existing);
		pDSPublicRepository.refresh(pDSPublic);
		PDSPublicDto dto = new PDSPublicDto(pDSPublic.getSeq(), pDSPublic.getId(), pDSPublic.getName(),
				pDSPublic.getNameEn(), pDSPublic.getTitle(), pDSPublic.getBodyType(),pDSPublic.getBody(), 
				pDSPublic.getWriter(), pDSPublic.getNote(),
				pDSPublic.getUseClass(), pDSPublic.getInserted(), pDSPublic.getInsertedId(), pDSPublic.getInsertedIp(),
				pDSPublic.getUpdated(), pDSPublic.getUpdatedId(), pDSPublic.getUpdatedIp(), pDSPublic.getPDSPublicFiles());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		
		//pDSPublicRepository.delete(seqList);
		
		for (Long seq : seqList) {
			List<Long> pDSPublicFileSeqList = new ArrayList<Long>();
			PDSPublic pDSPublic = pDSPublicRepository.findBySeq(seq);
			List<PDSPublicFile> pDSPublicFileList = pDSPublic.getPDSPublicFiles();
			
			for (PDSPublicFile pDSPublicFile : pDSPublicFileList) {				
				pDSPublicFileSeqList.add(pDSPublicFile.getSeq());
			}
			//PDSPublicFile 객체 먼저 삭제
			pDSPublicFileServiceImpl.delete(pDSPublicFileSeqList);
			
			//PDSPublic 자료 삭제
			pDSPublicRepository.delete(seq);			
		}
	}

	@Override
	public void countUpdate(Long seq) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		PDSPublic pDSPublic = pDSPublicRepository.findBySeq(seq);
		PDSPublic existing = pDSPublicRepository.findBySeq(seq);
		pDSPublic.setBodyType(existing.getBodyType() + 1);
		updateUtil.copyNonNullProperties(pDSPublic, existing);
		// dynamic update end
		pDSPublic =  pDSPublicRepository.save(existing);
		pDSPublicRepository.refresh(pDSPublic);
	}
}
