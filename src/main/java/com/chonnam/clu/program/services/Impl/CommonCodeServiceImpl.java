package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.MajorDto;
import com.chonnam.clu.program.dto.TopAndBottomCode;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.JobLogRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class CommonCodeServiceImpl implements CommonCodeService {
	
	private final Logger LOG = LogManager.getLogger(CommonCodeServiceImpl.class);

	private final String TABLE_NAME = "COMMONCODE";

	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private JobLogRepository jobLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = commonCodeRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public CommonCodeDto getOneById(String id) {
		CommonCode commonCode = commonCodeRepository.findById(id);
		CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
				commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
				commonCode.getAlias(), commonCode.getDepth(), 
				commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
				commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
				commonCode.getLen(),
				commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
				commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
				commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		return dto;
	}
	


	@Override
	public CommonCodeDto getOneBySeq(Long seq) {
		CommonCode commonCode =  commonCodeRepository.getOne(seq);
		CommonCodeDto dto = null;
		
		if(commonCode!=null) {			
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(), 
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		}
		
		return dto;
	}


	@Override
	public CommonCodeDto insert(CommonCode commonCode) {
		commonCode.setUseClass(1);
		commonCode.setInserted(new Date());
		commonCode = commonCodeRepository.save(commonCode);
		commonCodeRepository.refresh(commonCode);
		CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
				commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
				commonCode.getAlias(), commonCode.getDepth(), 
				commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
				commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
				commonCode.getLen(),
				commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
				commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
				commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		return dto;
	}

	
	@Override
	public CommonCodeDto update(CommonCode commonCode) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		CommonCode existing = commonCodeRepository.getOne(commonCode.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(commonCode, existing);
		// dynamic update end
		commonCode =  commonCodeRepository.save(existing);
		commonCodeRepository.refresh(commonCode);
		CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
				commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
				commonCode.getAlias(), commonCode.getDepth(),
				commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
				commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
				commonCode.getLen(),
				commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
				commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
				commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		return dto;
	}

	@Override
	public CommonCodeDto update(String id, CommonCode commonCode) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		CommonCode existing = commonCodeRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(commonCode, existing);
		// dynamic update end
		commonCode =  commonCodeRepository.save(existing);
		commonCodeRepository.refresh(commonCode);
		CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
				commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
				commonCode.getAlias(), commonCode.getDepth(),
				commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
				commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
				commonCode.getLen(),
				commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
				commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
				commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		return dto;
	}

	@Override
	public void updateDelete(Long seq) {
		commonCodeRepository.updateDelete(seq);
	}
	
	@Transactional
	@Override
	public void delete(Long seq, Staff staff) {
		
		String jobKind ="D";
		String jsonLogData ="";
		String logData="";
		Long insertedId =-1L;
		Integer result = 0;
		JobLog jobLog = null;
		
		if(staff != null) {
			insertedId = staff.getSeq();
		}
		CommonCode commonCode = commonCodeRepository.findBySeq(seq);
		result = commonCodeRepository.delete(seq);
		
		if(result > 0) {
			jobLog = new JobLog();
			ObjectMapper mapper = new ObjectMapper();
			try {
				jsonLogData = mapper.writeValueAsString(commonCode);
			} catch (JsonProcessingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			logData = "commoncode data delete [seq : " + seq + ", name : " + commonCode.getName() + ", id : " + commonCode.getId()+ ", parent : " + commonCode.getParentCode() + "] ";
			jobLog.setTableName(TABLE_NAME);
			jobLog.setJobKind(jobKind);
			jobLog.setJsonLogData(jsonLogData);
			jobLog.setLogData(logData);
			jobLog.setInserted(new Date());
			jobLog.setInsertedId(insertedId);
			jobLog.setInsertedIp("");
			jobLogRepository.save(jobLog);
		}

	}
	

	@Override
	public List<CommonCodeDto> findByProgramCodeList() {
		List<CommonCode> list =  commonCodeRepository.findByProgramCodeList();
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(), 
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public List<CommonCodeDto> findByProgramCode(String classCode) {
		List<CommonCode> list =  commonCodeRepository.findByProgramCode(classCode);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public List<CommonCodeDto> findByProgramClassificationCodeList(String classCode, String middleCode, String courseCode) {
		List<CommonCode> list =  commonCodeRepository.findByProgramClassificationCodeList(classCode, middleCode, courseCode, 1);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public List<CommonCodeDto> findCommonCodes() {
		List<CommonCode> list =  commonCodeRepository.findCommonCodes(null);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public CommonCodeDto findCommonCodeByClassCode(String classCode) {
		CommonCode commonCode =  commonCodeRepository.findCommonCodeByClassCode(classCode);
		CommonCodeDto dto = null;
		
		if(commonCode!=null) {			
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		}
		return dto;
	}
	
	@Override
	public List<CommonCodeDto> findMiddleCodesByClassCode(String classCode, Integer useClass) {
		List<CommonCode> list =  commonCodeRepository.findMiddleCodesByClassCode(classCode, useClass);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public List<CommonCodeDto> findParentList(Long parentSeq, Integer useClass) {
		List<CommonCode> list =  commonCodeRepository.findParentList(parentSeq, useClass);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	
	
	@Override
	public CommonCodeDto findMiddleCodesByClassCodeAndMiddleCode(String classCode, String middleCode) {
		CommonCode commonCode =  commonCodeRepository.findMiddleCodesByClassCodeAndMiddleCode(classCode, middleCode);
		CommonCodeDto dto = null;
		
		if(commonCode!=null) {			
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		}
		return dto;
	}
	
	@Override
	public List<CommonCodeDto> findDetailCodesByClassCodeAndMiddleCode(String classCode, String middleCode, Integer useClass, Integer award) {
		List<CommonCode> list =  commonCodeRepository.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode,  useClass, award);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public CommonCodeDto findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(String classCode, String middleCode, String detailCode) {
		CommonCode commonCode =  commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(classCode, middleCode, detailCode);
		CommonCodeDto dto = null;
		
		if(commonCode!=null) {			
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		}
		return dto;
	}
	
	@Override
	public List<CommonCodeDto> findByClassCode(String classCode, Integer useClass) {
		List<CommonCode> list =  commonCodeRepository.findByClassCode(classCode, useClass);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	@Override
	public List<CommonCodeDto> findByMiddleCode(String classCode, String middleCode, Integer useClass) {
		List<CommonCode> list =  commonCodeRepository.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, null);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	/*
	@Override
	public List<CommonCodeDto> findByProgramParentSeq(String classCode, String middleCode, Long parentSeq) {
		List<CommonCode> list =  commonCodeRepository.findByProgramParentSeq(classCode, middleCode, parentSeq);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);	
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(), commonCode.getLevel(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	*/
	@Override
	public List<CommonCodeDto> findByParentSeq(Long parentSeq) {
		List<CommonCode> list =  commonCodeRepository.findByParentSeq(parentSeq, 1);
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();

		
		for (int i = 0; i < list.size(); i++) {
			CommonCodeDto dto = null;
			CommonCode commonCode = list.get(i);	
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
			
			if(dto != null) dtoList.add(dto);
		}
		
		return dtoList;
	}
	
	
	//프로그램이름(상)+(하) 조합 조회
	@Override
	public List<TopAndBottomCode> findByProgramBottomAndTopCodeList(Integer useClass) {
		List<TopAndBottomCode> dtoList =  commonCodeRepository.findByProgramBottomAndTopCodeList(useClass);
				
		return dtoList;
	}
	

	@Override
	public CommonCodeDto findByProgramParentSeqAndId(String classCode, String middleCode, Long parentSeq, String id) {
		CommonCode commonCode =  commonCodeRepository.findByProgramParentSeqAndId(classCode,middleCode,parentSeq, id);
		CommonCodeDto dto = null;
		
		if(commonCode!=null) {			
			dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
					commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
					commonCode.getAlias(), commonCode.getDepth(),
					commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
					commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
					commonCode.getLen(),
					commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
					commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
					commonCode.getUpdatedId(), commonCode.getUpdatedIp());
		}
		return dto;
	}

	@Override
	public Long checkDeletable(Long seq) {
		return commonCodeRepository.checkDeletable(seq);
	}

	@Override
	public CommonCode findBySeqOrigin(Long seq) {
		return commonCodeRepository.findBySeq(seq);
	}
	
	

}
