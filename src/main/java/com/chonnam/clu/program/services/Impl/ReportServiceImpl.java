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

import com.chonnam.clu.file.models.ReportFile;
import com.chonnam.clu.file.services.impl.ReportFileServiceImpl;
import com.chonnam.clu.program.dto.ReportDto;
import com.chonnam.clu.program.models.Report;
import com.chonnam.clu.program.repositories.ReportRepository;
import com.chonnam.clu.program.services.ReportService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;

@Service
public class ReportServiceImpl implements ReportService {
	
	private final Logger LOG = LogManager.getLogger(ReportServiceImpl.class);

	@Autowired
	private ReportRepository reportRepository;

	@Autowired
	ReportFileServiceImpl reportfileserviceimpl;

	@Override
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<Report> reportSpecification, Pageable pageable) {
		Page<Report> reports = reportRepository.findAll(reportSpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", reports.getTotalElements());
		returnPageData.put("data", reports.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = reportRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ReportDto getOneById(String id) {
		Report report =  reportRepository.findById(id);
		ReportDto dto = new ReportDto(report.getSeq(), report.getId(), report.getName(),
				report.getNameEn(), report.getTitle(), report.getBodyType(),report.getBody(), 
				report.getWriter(), report.getNote(),
				report.getUseClass(), report.getInserted(), report.getInsertedId(), report.getInsertedIp(),
				report.getUpdated(), report.getUpdatedId(), report.getUpdatedIp(), report.getReportFiles());
		return dto;
	}

	@Override
	public ReportDto getOneBySeq(Long seq) {
		Report report =  reportRepository.getOne(seq);
		ReportDto dto = null;

		if (report!=null) {
			dto = new ReportDto(report.getSeq(), report.getId(), report.getName(),
					report.getNameEn(), report.getTitle(), report.getBodyType(), report.getBody(), 
					report.getWriter(), report.getNote(),
					report.getUseClass(), report.getInserted(), report.getInsertedId(), report.getInsertedIp(),
					report.getUpdated(), report.getUpdatedId(), report.getUpdatedIp(), report.getReportFiles());
		}
		return dto;
	}
	
	@Override
	public ReportDto insert(Report report) {
		report.setUseClass(1);
		report.setInserted(new Date());

		report = reportRepository.save(report);
		reportRepository.refresh(report);

		ReportDto dto = new ReportDto(report.getSeq(), report.getId(), report.getName(),
				report.getNameEn(), report.getTitle(), report.getBodyType(),report.getBody(), 
				report.getWriter(), report.getNote(),
				report.getUseClass(), report.getInserted(), report.getInsertedId(), report.getInsertedIp(),
				report.getUpdated(), report.getUpdatedId(), report.getUpdatedIp(), report.getReportFiles());

		return dto;
	}

	
	@Override
	public ReportDto update(Report report) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Report existing = reportRepository.getOne(report.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(report, existing);
		// dynamic update end
		report =  reportRepository.save(existing);
		reportRepository.refresh(report);

		ReportDto dto = new ReportDto(report.getSeq(), report.getId(), report.getName(),
				report.getNameEn(), report.getTitle(), report.getBodyType(),report.getBody(), 
				report.getWriter(), report.getNote(),
				report.getUseClass(), report.getInserted(), report.getInsertedId(), report.getInsertedIp(),
				report.getUpdated(), report.getUpdatedId(), report.getUpdatedIp(), report.getReportFiles());
		return dto;
	}

	@Override
	public ReportDto update(String id, Report report) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Report existing = reportRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(report, existing);
		// dynamic update end
		report =  reportRepository.save(existing);
		reportRepository.refresh(report);
		ReportDto dto = new ReportDto(report.getSeq(), report.getId(), report.getName(),
				report.getNameEn(), report.getTitle(), report.getBodyType(),report.getBody(), 
				report.getWriter(), report.getNote(),
				report.getUseClass(), report.getInserted(), report.getInsertedId(), report.getInsertedIp(),
				report.getUpdated(), report.getUpdatedId(), report.getUpdatedIp(), report.getReportFiles());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		for (Long seq : seqList) {
			List<Long> reportFileSeqList = new ArrayList<Long>();
			Report report = reportRepository.findBySeq(seq);
			List<ReportFile> fileList = report.getReportFiles();
			
			for (ReportFile reportFile : fileList) {
				LOG.info("is file : " + reportFile.getFileName());
				reportFileSeqList.add(reportFile.getSeq());
			}
			//NoticeFile 객체 먼저 삭제
			reportfileserviceimpl.delete(reportFileSeqList);
			
			//Notice 자료 삭제
			reportRepository.delete(seq);
		}
	}

	@Override
	public void countUpdate(Long seq) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Report report = reportRepository.findBySeq(seq);
		Report existing = reportRepository.findBySeq(seq);
		report.setBodyType(existing.getBodyType() + 1);
		updateUtil.copyNonNullProperties(report, existing);
		// dynamic update end
		report =  reportRepository.save(existing);
		reportRepository.refresh(report);
	}

}
