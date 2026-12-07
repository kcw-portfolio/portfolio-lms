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

import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramApplyUploadLog;
import com.chonnam.clu.excel.upload.repositories.ProgramApplyUploadLogRepository;
import com.chonnam.clu.excel.upload.services.ProgramApplyUploadLogService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramApplyUploadLogServiceImpl implements ProgramApplyUploadLogService {
	
	private final Logger LOG = LogManager.getLogger(ProgramApplyUploadLogServiceImpl.class);

	@Autowired
	private ProgramApplyUploadLogRepository programApplyUploadLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programApplyUploadLogRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramApplyUploadLogDto getOneBySeq(Long seq) {
		ProgramApplyUploadLog programApplyUploadLog =  programApplyUploadLogRepository.getOne(seq);
		ProgramApplyUploadLogDto dto = null;
		
		if (programApplyUploadLog != null) {
			dto = new ProgramApplyUploadLogDto(programApplyUploadLog.getSeq(), programApplyUploadLog.getOriginalSeq(),
					programApplyUploadLog.getProgramUploadSeq(), programApplyUploadLog.getProgramName(),
					programApplyUploadLog.getProgramUniversityName(), programApplyUploadLog.getOldProgramCode(),
					programApplyUploadLog.getNewProgramCode(), programApplyUploadLog.getStudentUploadSeq(),
					programApplyUploadLog.getStudentName(), programApplyUploadLog.getStudentUniversityName(),
					programApplyUploadLog.getStudentProgramCount(), programApplyUploadLog.getErrorCode(),
					programApplyUploadLog.getErrorMessage());
		}

		return dto;
	}


	@Override
	public ProgramApplyUploadLogDto insert(ProgramApplyUploadLog programApplyUploadLog) {
		programApplyUploadLog = programApplyUploadLogRepository.save(programApplyUploadLog);
		programApplyUploadLogRepository.refresh(programApplyUploadLog);
		ProgramApplyUploadLogDto dto = new ProgramApplyUploadLogDto(programApplyUploadLog.getSeq(), programApplyUploadLog.getOriginalSeq(),
				programApplyUploadLog.getProgramUploadSeq(), programApplyUploadLog.getProgramName(),
				programApplyUploadLog.getProgramUniversityName(), programApplyUploadLog.getOldProgramCode(),
				programApplyUploadLog.getNewProgramCode(), programApplyUploadLog.getStudentUploadSeq(),
				programApplyUploadLog.getStudentName(), programApplyUploadLog.getStudentUniversityName(),
				programApplyUploadLog.getStudentProgramCount(), programApplyUploadLog.getErrorCode(),
				programApplyUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public ProgramApplyUploadLogDto update(ProgramApplyUploadLog programApplyUploadLog) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramApplyUploadLog existing = programApplyUploadLogRepository.getOne(programApplyUploadLog.getSeq());
		updateUtil.copyNonNullProperties(programApplyUploadLog, existing);
		// dynamic update end
		programApplyUploadLog =  programApplyUploadLogRepository.save(existing);
		programApplyUploadLogRepository.refresh(programApplyUploadLog);
		ProgramApplyUploadLogDto dto = new ProgramApplyUploadLogDto(programApplyUploadLog.getSeq(), programApplyUploadLog.getOriginalSeq(),
				programApplyUploadLog.getProgramUploadSeq(), programApplyUploadLog.getProgramName(),
				programApplyUploadLog.getProgramUniversityName(), programApplyUploadLog.getOldProgramCode(),
				programApplyUploadLog.getNewProgramCode(), programApplyUploadLog.getStudentUploadSeq(),
				programApplyUploadLog.getStudentName(), programApplyUploadLog.getStudentUniversityName(),
				programApplyUploadLog.getStudentProgramCount(), programApplyUploadLog.getErrorCode(),
				programApplyUploadLog.getErrorMessage());
		return dto;
	}


	
	@Override
	public void delete(List<Long> seqList) {
		programApplyUploadLogRepository.delete(seqList);
	}

}
