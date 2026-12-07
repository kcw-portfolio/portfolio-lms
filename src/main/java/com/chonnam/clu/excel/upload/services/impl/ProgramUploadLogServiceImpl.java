package com.chonnam.clu.excel.upload.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramUploadLog;
import com.chonnam.clu.excel.upload.repositories.ProgramUploadLogRepository;
import com.chonnam.clu.excel.upload.services.ProgramUploadLogService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramUploadLogServiceImpl implements ProgramUploadLogService {
	
	private final Logger LOG = LogManager.getLogger(ProgramUploadLogServiceImpl.class);

	@Autowired
	private ProgramUploadLogRepository programUploadLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programUploadLogRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramUploadLogDto getOneBySeq(Long seq) {
		ProgramUploadLog programUploadLog =  programUploadLogRepository.getOne(seq);
		ProgramUploadLogDto dto = null;
		
		if (programUploadLog != null) {
			dto = new ProgramUploadLogDto(programUploadLog.getSeq(),
					programUploadLog.getProgramUploadSeq(), programUploadLog.getId(), programUploadLog.getName(),
					programUploadLog.getNameEn(), programUploadLog.getOldProgramCode(),
					programUploadLog.getNewProgramCode(), programUploadLog.getAnnualSeq(),
					programUploadLog.getAnnualName(), programUploadLog.getUniversitySeq(),
					programUploadLog.getUniversityCode(), programUploadLog.getUniversityName(),
					programUploadLog.getCourseSeq(), programUploadLog.getCourseCode(),
					programUploadLog.getCourseName(), programUploadLog.getTopProgramSeq(),
					programUploadLog.getTopProgramCode(), programUploadLog.getTopProgramName(),
					programUploadLog.getBottomProgramSeq(), programUploadLog.getBottomProgramCode(),
					programUploadLog.getBottomProgramName(), programUploadLog.getApplyDate(),
					programUploadLog.getApproveDate(), programUploadLog.getReceiptDate(),
					programUploadLog.getReceiptDateSeq(), programUploadLog.getProgramCode(),
					programUploadLog.getProgramStatus(), programUploadLog.getErrorCode(),
					programUploadLog.getErrorMessage());
		}

		return dto;
	}


	@Override
	public ProgramUploadLogDto insert(ProgramUploadLog programUploadLog) {
		programUploadLog = programUploadLogRepository.save(programUploadLog);
		programUploadLogRepository.refresh(programUploadLog);
		ProgramUploadLogDto dto = new ProgramUploadLogDto(programUploadLog.getSeq(),
				programUploadLog.getProgramUploadSeq(), programUploadLog.getId(), programUploadLog.getName(),
				programUploadLog.getNameEn(), programUploadLog.getOldProgramCode(),
				programUploadLog.getNewProgramCode(), programUploadLog.getAnnualSeq(),
				programUploadLog.getAnnualName(), programUploadLog.getUniversitySeq(),
				programUploadLog.getUniversityCode(), programUploadLog.getUniversityName(),
				programUploadLog.getCourseSeq(), programUploadLog.getCourseCode(),
				programUploadLog.getCourseName(), programUploadLog.getTopProgramSeq(),
				programUploadLog.getTopProgramCode(), programUploadLog.getTopProgramName(),
				programUploadLog.getBottomProgramSeq(), programUploadLog.getBottomProgramCode(),
				programUploadLog.getBottomProgramName(), programUploadLog.getApplyDate(),
				programUploadLog.getApproveDate(), programUploadLog.getReceiptDate(),
				programUploadLog.getReceiptDateSeq(), programUploadLog.getProgramCode(),
				programUploadLog.getProgramStatus(), programUploadLog.getErrorCode(),
				programUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public ProgramUploadLogDto update(ProgramUploadLog programUploadLog) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramUploadLog existing = programUploadLogRepository.getOne(programUploadLog.getSeq());
		updateUtil.copyNonNullProperties(programUploadLog, existing);
		// dynamic update end
		programUploadLog =  programUploadLogRepository.save(existing);
		programUploadLogRepository.refresh(programUploadLog);
		ProgramUploadLogDto dto = new ProgramUploadLogDto(programUploadLog.getSeq(),
				programUploadLog.getProgramUploadSeq(), programUploadLog.getId(), programUploadLog.getName(),
				programUploadLog.getNameEn(), programUploadLog.getOldProgramCode(),
				programUploadLog.getNewProgramCode(), programUploadLog.getAnnualSeq(),
				programUploadLog.getAnnualName(), programUploadLog.getUniversitySeq(),
				programUploadLog.getUniversityCode(), programUploadLog.getUniversityName(),
				programUploadLog.getCourseSeq(), programUploadLog.getCourseCode(),
				programUploadLog.getCourseName(), programUploadLog.getTopProgramSeq(),
				programUploadLog.getTopProgramCode(), programUploadLog.getTopProgramName(),
				programUploadLog.getBottomProgramSeq(), programUploadLog.getBottomProgramCode(),
				programUploadLog.getBottomProgramName(), programUploadLog.getApplyDate(),
				programUploadLog.getApproveDate(), programUploadLog.getReceiptDate(),
				programUploadLog.getReceiptDateSeq(), programUploadLog.getProgramCode(),
				programUploadLog.getProgramStatus(), programUploadLog.getErrorCode(),
				programUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		programUploadLogRepository.delete(seqList);
	}

}
