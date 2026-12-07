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

import com.chonnam.clu.file.models.NoticeFile;
import com.chonnam.clu.file.repositories.NoticeFileRepository;
import com.chonnam.clu.file.services.impl.NoticeFileServiceImpl;
import com.chonnam.clu.program.dto.NoticeDto;
import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.program.repositories.NoticeRepository;
import com.chonnam.clu.program.services.NoticeService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class NoticeServiceImpl implements NoticeService {
	
	private final Logger LOG = LogManager.getLogger(NoticeServiceImpl.class);

	
	@Autowired
	private NoticeRepository noticeRepository;
	
	@Autowired
	private NoticeFileRepository noticeFileRepository;

	@Autowired
	NoticeFileServiceImpl noticeFileServiceImpl; 

	@Override
	public Map<String,Object> findByStartDateAndEndDate(Specification<Notice> noticeSpecification, Pageable pageable) {

		Page<Notice> notices = noticeRepository.findAll(noticeSpecification,pageable);
		Map<String,Object> returnPageData = new HashMap<>();

		returnPageData.put("total",notices.getTotalElements());
		returnPageData.put("data",notices.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = noticeRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public NoticeDto getOneById(String id) {
		Notice notice =  noticeRepository.findById(id);
		NoticeDto dto = new NoticeDto(notice.getSeq(), notice.getId(), notice.getName(),
				notice.getNameEn(), notice.getTitle(), notice.getBodyType(),notice.getBody(), 
				notice.getWriter(), notice.getNote(),
				notice.getUseClass(), notice.getInserted(), notice.getInsertedId(), notice.getInsertedIp(),
				notice.getUpdated(), notice.getUpdatedId(), notice.getUpdatedIp(), notice.getNoticeFiles());
		return dto;
	}

	@Override
	public NoticeDto getOneBySeq(Long seq) {
		Notice notice =  noticeRepository.getOne(seq);
		NoticeDto dto = null;
		
		if(notice!=null) {			
			dto = new NoticeDto(notice.getSeq(), notice.getId(), notice.getName(),
					notice.getNameEn(), notice.getTitle(), notice.getBodyType(),notice.getBody(), 
					notice.getWriter(), notice.getNote(),
					notice.getUseClass(), notice.getInserted(), notice.getInsertedId(), notice.getInsertedIp(),
					notice.getUpdated(), notice.getUpdatedId(), notice.getUpdatedIp(), notice.getNoticeFiles());
		}
		
		return dto;
	}
	
	@Override
	public NoticeDto insert(Notice notice) {
		notice.setUseClass(1);
		notice.setInserted(new Date());
		notice = noticeRepository.save(notice);
		noticeRepository.refresh(notice);
		NoticeDto dto = new NoticeDto(notice.getSeq(), notice.getId(), notice.getName(),
				notice.getNameEn(), notice.getTitle(), notice.getBodyType(),notice.getBody(), 
				notice.getWriter(), notice.getNote(),
				notice.getUseClass(), notice.getInserted(), notice.getInsertedId(), notice.getInsertedIp(),
				notice.getUpdated(), notice.getUpdatedId(), notice.getUpdatedIp(), notice.getNoticeFiles());
		return dto;
	}

	
	@Override
	public NoticeDto update(Notice notice) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Notice existing = noticeRepository.getOne(notice.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(notice, existing);
		// dynamic update end
		notice =  noticeRepository.save(existing);
		noticeRepository.refresh(notice);
		NoticeDto dto = new NoticeDto(notice.getSeq(), notice.getId(), notice.getName(),
				notice.getNameEn(), notice.getTitle(), notice.getBodyType(),notice.getBody(), 
				notice.getWriter(), notice.getNote(),
				notice.getUseClass(), notice.getInserted(), notice.getInsertedId(), notice.getInsertedIp(),
				notice.getUpdated(), notice.getUpdatedId(), notice.getUpdatedIp(), notice.getNoticeFiles());
		return dto;
	}

	@Override
	public NoticeDto update(String id, Notice notice) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Notice existing = noticeRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(notice, existing);
		// dynamic update end
		notice =  noticeRepository.save(existing);
		noticeRepository.refresh(notice);
		NoticeDto dto = new NoticeDto(notice.getSeq(), notice.getId(), notice.getName(),
				notice.getNameEn(), notice.getTitle(), notice.getBodyType(),notice.getBody(), 
				notice.getWriter(), notice.getNote(),
				notice.getUseClass(), notice.getInserted(), notice.getInsertedId(), notice.getInsertedIp(),
				notice.getUpdated(), notice.getUpdatedId(), notice.getUpdatedIp(), notice.getNoticeFiles());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		
		//noticeRepository.delete(seqList);
		
		for (Long seq : seqList) {
			List<Long> noticeFileSeqList = new ArrayList<Long>();
			Notice notice = noticeRepository.findBySeq(seq);
			List<NoticeFile> fileList = notice.getNoticeFiles();
			
			for (NoticeFile noticeFile : fileList) {				
				noticeFileSeqList.add(noticeFile.getSeq());
			}
			//NoticeFile 객체 먼저 삭제
			noticeFileServiceImpl.delete(noticeFileSeqList);
			
			//Notice 자료 삭제
			noticeRepository.delete(seq);			
		}
	}

	@Override
	public void countUpdate(Long seq) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Notice notice = noticeRepository.findBySeq(seq);
		Notice existing = noticeRepository.findBySeq(seq);
		notice.setBodyType(existing.getBodyType() + 1);
		updateUtil.copyNonNullProperties(notice, existing);
		// dynamic update end
		notice =  noticeRepository.save(existing);
		noticeRepository.refresh(notice);
	}

}
