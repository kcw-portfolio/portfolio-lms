package com.chonnam.clu.excel.upload.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUploadLog;
import com.chonnam.clu.excel.upload.repositories.ProgramMappingUploadLogRepository;
import com.chonnam.clu.excel.upload.services.ProgramMappingUploadLogService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramMappingUploadLogServiceImpl implements ProgramMappingUploadLogService {
	
	private final Logger LOG = LogManager.getLogger(ProgramMappingUploadLogServiceImpl.class);

	@Autowired
	private ProgramMappingUploadLogRepository programMappingUploadLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programMappingUploadLogRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramMappingUploadLogDto getOneBySeq(Long seq) {
		ProgramMappingUploadLog programMappingUploadLog =  programMappingUploadLogRepository.getOne(seq);
		ProgramMappingUploadLogDto dto = null;
		
		if(programMappingUploadLog!=null) {			
			dto = new ProgramMappingUploadLogDto(programMappingUploadLog.getSeq(),programMappingUploadLog.getProgramMappingUploadSeq(),
					programMappingUploadLog.getOldUniversitySeq(), programMappingUploadLog.getOldUniversityCode(),
					programMappingUploadLog.getOldUniversityName(), programMappingUploadLog.getOldCourseSeq(),
					programMappingUploadLog.getOldCourseCode(), programMappingUploadLog.getOldCourseName(),
					programMappingUploadLog.getOldYearMonth(), programMappingUploadLog.getOldNum(), programMappingUploadLog.getOldPeriod(),
					programMappingUploadLog.getOldProgramCode(), programMappingUploadLog.getOldProgramCodePeriod(),
					programMappingUploadLog.getOldProgramName(), programMappingUploadLog.getNewProgramName(),
					programMappingUploadLog.getNewUniversitySeq(), programMappingUploadLog.getNewUniversityCode(),
					programMappingUploadLog.getNewUniversityName(), programMappingUploadLog.getNewCourseSeq(),
					programMappingUploadLog.getNewCourseCode(), programMappingUploadLog.getNewCourseName(),
					programMappingUploadLog.getNewTopProgramSeq(), programMappingUploadLog.getNewTopProgramCode(),
					programMappingUploadLog.getNewTopProgramName(), programMappingUploadLog.getNewBottomProgramSeq(),
					programMappingUploadLog.getNewBottomProgramCode(), programMappingUploadLog.getNewBottomProgramName(),
					programMappingUploadLog.getNewYearMonth(), programMappingUploadLog.getNewYearMonthDate(),
					programMappingUploadLog.getNewProgramSeq(), programMappingUploadLog.getNewNum(), programMappingUploadLog.getNewProgramCode(),
					programMappingUploadLog.getErrorCode(), programMappingUploadLog.getErrorMessage());
		}
		
		return dto;
	}


	@Override
	public ProgramMappingUploadLogDto insert(ProgramMappingUploadLog programMappingUploadLog) {
		programMappingUploadLog = programMappingUploadLogRepository.save(programMappingUploadLog);
		programMappingUploadLogRepository.refresh(programMappingUploadLog);
		ProgramMappingUploadLogDto dto = new ProgramMappingUploadLogDto(programMappingUploadLog.getSeq(),programMappingUploadLog.getProgramMappingUploadSeq(),
				programMappingUploadLog.getOldUniversitySeq(), programMappingUploadLog.getOldUniversityCode(),
				programMappingUploadLog.getOldUniversityName(), programMappingUploadLog.getOldCourseSeq(),
				programMappingUploadLog.getOldCourseCode(), programMappingUploadLog.getOldCourseName(),
				programMappingUploadLog.getOldYearMonth(), programMappingUploadLog.getOldNum(), programMappingUploadLog.getOldPeriod(),
				programMappingUploadLog.getOldProgramCode(), programMappingUploadLog.getOldProgramCodePeriod(),
				programMappingUploadLog.getOldProgramName(), programMappingUploadLog.getNewProgramName(),
				programMappingUploadLog.getNewUniversitySeq(), programMappingUploadLog.getNewUniversityCode(),
				programMappingUploadLog.getNewUniversityName(), programMappingUploadLog.getNewCourseSeq(),
				programMappingUploadLog.getNewCourseCode(), programMappingUploadLog.getNewCourseName(),
				programMappingUploadLog.getNewTopProgramSeq(), programMappingUploadLog.getNewTopProgramCode(),
				programMappingUploadLog.getNewTopProgramName(), programMappingUploadLog.getNewBottomProgramSeq(),
				programMappingUploadLog.getNewBottomProgramCode(), programMappingUploadLog.getNewBottomProgramName(),
				programMappingUploadLog.getNewYearMonth(), programMappingUploadLog.getNewYearMonthDate(),
				programMappingUploadLog.getNewProgramSeq(), programMappingUploadLog.getNewNum(), programMappingUploadLog.getNewProgramCode(),
				programMappingUploadLog.getErrorCode(), programMappingUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public ProgramMappingUploadLogDto update(ProgramMappingUploadLog programMappingUploadLog) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramMappingUploadLog existing = programMappingUploadLogRepository.getOne(programMappingUploadLog.getSeq());
		updateUtil.copyNonNullProperties(programMappingUploadLog, existing);
		// dynamic update end
		programMappingUploadLog =  programMappingUploadLogRepository.save(existing);
		programMappingUploadLogRepository.refresh(programMappingUploadLog);
		ProgramMappingUploadLogDto dto = new ProgramMappingUploadLogDto(programMappingUploadLog.getSeq(), programMappingUploadLog.getProgramMappingUploadSeq(),
				programMappingUploadLog.getOldUniversitySeq(), programMappingUploadLog.getOldUniversityCode(),
				programMappingUploadLog.getOldUniversityName(), programMappingUploadLog.getOldCourseSeq(),
				programMappingUploadLog.getOldCourseCode(), programMappingUploadLog.getOldCourseName(),
				programMappingUploadLog.getOldYearMonth(), programMappingUploadLog.getOldNum(), programMappingUploadLog.getOldPeriod(),
				programMappingUploadLog.getOldProgramCode(), programMappingUploadLog.getOldProgramCodePeriod(),
				programMappingUploadLog.getOldProgramName(), programMappingUploadLog.getNewProgramName(),
				programMappingUploadLog.getNewUniversitySeq(), programMappingUploadLog.getNewUniversityCode(),
				programMappingUploadLog.getNewUniversityName(), programMappingUploadLog.getNewCourseSeq(),
				programMappingUploadLog.getNewCourseCode(), programMappingUploadLog.getNewCourseName(),
				programMappingUploadLog.getNewTopProgramSeq(), programMappingUploadLog.getNewTopProgramCode(),
				programMappingUploadLog.getNewTopProgramName(), programMappingUploadLog.getNewBottomProgramSeq(),
				programMappingUploadLog.getNewBottomProgramCode(), programMappingUploadLog.getNewBottomProgramName(),
				programMappingUploadLog.getNewYearMonth(), programMappingUploadLog.getNewYearMonthDate(),
				programMappingUploadLog.getNewProgramSeq(), programMappingUploadLog.getNewNum(), programMappingUploadLog.getNewProgramCode(),
				programMappingUploadLog.getErrorCode(), programMappingUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		programMappingUploadLogRepository.delete(seqList);
	}

}
