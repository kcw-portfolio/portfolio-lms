package com.chonnam.clu.program.services.Impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.file.models.ProgramOnlineFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.services.impl.ProgramOnlineFileServiceImpl;
import com.chonnam.clu.file.services.impl.ProgramPlanFileServiceImpl;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.ProgramCount;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.JobLogRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class ProgramServiceImpl implements ProgramService {

	private final Logger LOG = LogManager.getLogger(ProgramServiceImpl.class);
	
	private final String TABLE_NAME = "PROGRAM";

	@Autowired
	private ProgramRepository programRepository;

	@Autowired
	private AnnualRepository annualRepository;

	@Autowired
	private CommonCodeRepository commonCodeRepository;

	@Autowired
	private ProgramApplyRepository programApplyRepository;

	@Autowired
	private ProgramPlanScheduleServiceImpl programPlanScheduleServiceImpl;

	@Autowired
	private ProgramPlanDetailServiceImpl programPlanDetailServiceImpl;

	@Autowired
	private ProgramPlanBudgetServiceImpl programPlanBudgetServiceImpl;

	@Autowired
	private ProgramOnlineFileServiceImpl programOnlineFileServiceImpl;

	@Autowired
	private ProgramPlanFileServiceImpl programPlanFileServiceImpl;

	@Autowired
	private JobLogRepository jobLogRepository;
	
	SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

	@Override
	public Map<String, Object> findByUniversityNameOrCourseNameOrProgramName(Specification<Program> programSpecification, Pageable pageable) {
		Page<Program> programs = programRepository.findAll(programSpecification, pageable);
		Map<String, Object> returnPageDatas = new HashMap<>();

		returnPageDatas.put("total", programs.getTotalElements());
		returnPageDatas.put("data", programs.getContent());

		return returnPageDatas;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programRepository.findAll(searchParam, parameters);
		return t;
	}
	
	@Override
	public <T> T findAllOnline(SearchParam searchParam, Map<String, String> parameters) {
		T t = programRepository.findAllOnline(searchParam, parameters);
		return t;
	}

	/*
	@Override
	public List<Program> findProgramProgramsForDashboard(Integer count) {
		List<Program> list = null;
		
		for (int i = 0; i < 4; i++) {
			List<Program> list2 = findProgramProgramsForDashboardByCourse(Long.parseLong(String.valueOf(i+1)), count);			
			for (Program program : list2) {
				list.add(program);
			}
		}		
		return list;
	}
	*/
	@Override
	public List<ProgramDto> findProgramsForDashboardByCourse(Long trackSeq, Integer count) {
		
		List<ProgramDto> programDtos =  programRepository.findProgramsForDashboardByCourse(trackSeq, count);
	
		return programDtos;
	}
	
	@Override
	public List<ProgramDto> findProgramCountsForDashboardByCourse(Long trackSeq, Integer count) {
		
		List<ProgramDto> programDtos =  programRepository.findProgramCountsForDashboardByCourse(trackSeq, count);
	
		return programDtos;
	}

	
	@Override
	public <T> ResponseEntity<?> findProgramCountsForDashboardByLogin(Staff staff) {
		
		ProgramCount programCount = new ProgramCount();
		try {
			List<Long[]> count = null;
			switch (staff.getLevel().getId().toString()) {
			case "201":				
				break;
			case "301":
				count = programRepository.findProgramCountsForDashboardByLogin(staff.getUniversity().getSeq(),  staff.getCourse().getSeq());
				break;
			case "501":
				//count = programRepository.findProgramCountsForDashboardByLogin(staff.getLevel().getId(), staff.getUniversity().getSeq(), staff.getCourse().getSeq());
				count = programRepository.findProgramCountsForDashboardByLogin(staff.getUniversity().getSeq(),  staff.getCourse().getSeq());
				break;
			case "701":
				count = programRepository.findProgramCountsForDashboardByLogin(staff.getUniversity().getSeq());
				break;
			case "990":
				count = programRepository.findProgramCountsForDashboardByLogin();
				break;
			case "999":
				count = programRepository.findProgramCountsForDashboardByLogin();
				break;
			default:
				break;
			}
			programCount.setAdvanceApply(count.get(0)[0]);
			programCount.setDeadline(count.get(0)[1]);
			programCount.setApply(count.get(0)[2]);
			programCount.setApproveOk(count.get(0)[3]);
			programCount.setApproveNokay(count.get(0)[4]);
			programCount.setReceiptOk(count.get(0)[5]);
			programCount.setReceiptNokay(count.get(0)[6]);
			programCount.setCancelApply(count.get(0)[7]);
			programCount.setCancelApproveOk(count.get(0)[8]);			
			programCount.setCancelApproveNokay(count.get(0)[9]);
			programCount.setCancelReceiptOk(count.get(0)[10]);
			programCount.setCancelReceiptNokay(count.get(0)[11]);
			programCount.setProcessing(count.get(0)[12]);
			programCount.setTerminate(count.get(0)[13]);
			
			return new ResponseEntity<Object>(programCount, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	public ProgramDto getOneById(String id) {
		Program program = programRepository.findById(id);

		Date currentDate = new Date();
		program.setActive(false);		//온라인 신청 불가
		//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
		if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {			
			if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
				program.setActive(true);
			}
		}
		List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
		String programStudentList = "";
		for (int j = 0; j < programApplies.size(); j++) {
			programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
		}				
		program.setNote(programStudentList);

		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
				program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
		return dto;
	}
	
	@Override
	public List<ProgramDto> findAllByStudentSeqAndSatisfaction(Long studentSeq) {
		List<ProgramDto> programDtos = new ArrayList<ProgramDto>();
		List<ProgramApply> list = programApplyRepository.findByStudentAndSatisfaction(studentSeq);
		for(ProgramApply programApply : list){
			if(programApply.getSatisfactions() != null && programApply.getSatisfactions().size() > 0){
				if(programApply.getSatisfactions().get(0).getSubmitDate() != null){
					continue;
				}
			}
			Program program = programApply.getProgram();
			ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
					program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
					program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
					program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
					program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
					program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
					program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
					program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
					program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
					program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
					program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
					program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
					program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
					program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
					program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
					program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
					program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
					program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
					program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
					program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
					program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
					program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
					program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
					program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());

			programDtos.add(dto);
		}
		return programDtos;
	}

	@Override
	public ProgramDto getOneBySeq(Long seq) {
		Program program =  programRepository.findBySeq(seq);
		ProgramDto dto = null;
		
		if(program!=null) {
			Date currentDate = new Date();
			program.setActive(false);		//온라인 신청 불가
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
				
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}
			}
			List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
			dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
					program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
					program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
					program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
					program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
					program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
					program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
					program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
					program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
					program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
					program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
					program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
					program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
					program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
					program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
					program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
					program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
					program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
					program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
					program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
					program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
					program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
					program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
					program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
		}
		
		return dto;
	}
	
	
	@Override
	public ProgramDto insert(Program program) {
	
		program.setUseClass(1);
		program.setInserted(new Date());
		if(program.getBodyType() == null) {
			program.setBodyType(1);	//html 타입으로 저장
		}
		//사전모집 일시 : -9시간 처리 시작---------------------------
		if(program.getRecruitStartDate() != null) {
			program.setRecruitStartDate(DateUtils.convertGMTTime(program.getRecruitStartDate(),0));
		}
		if(program.getRecruitEndDate() != null) {
			program.setRecruitEndDate(DateUtils.convertGMTTime(program.getRecruitEndDate(),0));
		}
		//사전모집 일시 : -9시간 처리 끝---------------------------
		
		//프로그램 기간 : -9시간 처리 시작---------------------------
		if(program.getScheduleStartDate() != null) {
			program.setScheduleStartDate(DateUtils.convertGMTTime(program.getScheduleStartDate(),0));
		}
		if(program.getScheduleEndDate() != null) {
			program.setScheduleEndDate(DateUtils.convertGMTTime(program.getScheduleEndDate(),1));				
		}
		//프로그램 기간 : -9시간 처리 끝---------------------------
		
		//만족도 조사일 : -9시간 처리 시작---------------------------
		if(program.getTemplateSatisfactionStartDate() != null) {
			program.setTemplateSatisfactionStartDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionStartDate(),0));
		}
		if(program.getTemplateSatisfactionEndDate() != null) {
			program.setTemplateSatisfactionEndDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionEndDate(),0));				
		}
		//만족도 조사일 : -9시간 처리 끝---------------------------
		if(program.getProgramClassification() != null) {
			
			CommonCode commonCodeProgramClassification =  commonCodeRepository.findBySeq(program.getProgramClassification().getSeq());		
			if(commonCodeProgramClassification!= null) {				
				//program.setBusinessProgramName(commonCodeProgramClassification.getName());
				program.setBusinessProgram(commonCodeProgramClassification.getParentCode());
			}			
		}
		
		//현재시간 비교하여 차년도 정보 자동 셋팅
		Date currentDate = new Date();
		Annual annual  = annualRepository.findByCurrentDate(currentDate);
		if(annual != null) {
			program.setAnnual(annual);
		} else {		
			LOG.info("program insert error...... ");
			return null;
		}
		
		//개설자의 대학교, 학부 정보로 프로그램 학교, 학부 정보 셋팅 
		if(program.getStaff()!=null) {	
			//전송 데이터로 처리
			//if(program.getStaff().getUniversity() != null ) program.setUniversity(program.getStaff().getUniversity());
			if(program.getStaff().getDepartment() != null ) program.setDepartment(program.getStaff().getDepartment());			
		}
		
		program.setProgramStatus(0);		//최초 등록시 사전 접수 상태로 셋팅
		program.setInserted(new Date());
		program = programRepository.save(program);
		programRepository.refresh(program);
		
		List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
		String programStudentList = "";
		for (int j = 0; j < programApplies.size(); j++) {
			programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
		}				
		program.setNote(programStudentList);

		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
				program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());


		return dto;
	}

	
	@Override
	public ProgramDto update(Program program, Integer statusCode) {
		
		UpdateUtil updateUtil = new UpdateUtil();
		Date currentDate = new Date();
		Date nexDate = null;		
		Calendar c = Calendar.getInstance(); 
		c.setTime(currentDate); 
		c.add(Calendar.DATE, 1);
		nexDate = c.getTime();
		
		Date currentDateCustomStart = null;
		Date currentDateCustomEnd = null;
		String currentDateStartStr = "";
		String currentDateEndStr = "";
		currentDateStartStr  = transFormat.format(currentDate).substring(0, 10) + " 00:00:00.000";
		currentDateEndStr  = transFormat.format(nexDate).substring(0, 10) + " 00:00:00.000";		
		LOG.debug("currentDateStartStr : " + currentDateStartStr + ", currentDateEndStr : " + currentDateEndStr);
		try {
			currentDateCustomStart = transFormat.parse(currentDateStartStr);
			currentDateCustomEnd = transFormat.parse(currentDateEndStr);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		//산업체 협력 내용(기타내용) 초기화 (기타 아닌경우)
		CommonCode cooperation = null;		
		if(program.getCooperation() != null && program.getCooperation().getSeq() != null) {
			cooperation = commonCodeRepository.findBySeq(program.getCooperation().getSeq());
			if(cooperation != null && cooperation.getName()!=null && !"기타".equalsIgnoreCase(cooperation.getName())) {
				program.setCooperationName("");
			}
		}
		//프로그램 상태 변경 처리가 아닌경우만 처리
		//사전모집 일시 : -9시간 처리 시작---------------------------
		if(program.getRecruitStartDate() != null) {
			program.setRecruitStartDate(DateUtils.convertGMTTime(program.getRecruitStartDate(),0));
		}
		if(program.getRecruitEndDate() != null) {
			program.setRecruitEndDate(DateUtils.convertGMTTime(program.getRecruitEndDate(),0));
		}
		//사전모집 일시 : -9시간 처리 끝---------------------------
		
		//프로그램 기간 : -9시간 처리 시작---------------------------
		if(program.getScheduleStartDate() != null) {
			program.setScheduleStartDate(DateUtils.convertGMTTime(program.getScheduleStartDate(),0));
		}
		if(program.getScheduleEndDate() != null) {
			program.setScheduleEndDate(DateUtils.convertGMTTime(program.getScheduleEndDate(),1));				
		}	
		//프로그램 기간 : -9시간 처리 끝---------------------------
		
		//만족도 조사일 : -9시간 처리 시작---------------------------
		if(program.getTemplateSatisfactionStartDate() != null) {
			program.setTemplateSatisfactionStartDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionStartDate(),0));
		}
		if(program.getTemplateSatisfactionEndDate() != null) {
			program.setTemplateSatisfactionEndDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionEndDate(),0));				
		}
		//만족도 조사일 : -9시간 처리 끝---------------------------
		
		if(program.getProgramClassification() != null) {
			
			CommonCode commonCodeProgramClassification =  commonCodeRepository.findBySeq(program.getProgramClassification().getSeq());		
			if(commonCodeProgramClassification!= null) {
				//program.getBusinessProgram(commonCodeProgramClassification.getName());
				program.setBusinessProgram(commonCodeProgramClassification.getParentCode());
			}
			
		}
		// dynamic update start
		Program existing = programRepository.getOne(program.getSeq());
		if(existing.getProgramStatus() == 1 && program.getProgramStatus() != null) { //마감 수정시 개설신청 상태로 변경하지 않게 하기 위함
			program.setProgramStatus(2);		//마감인경우 - 개설신청 상태로 변경
			program.setApplyDate(currentDate);
		}
		
		//프로그램 상태(DB) 가 마감이고 사전 모집 일시 시작일, 종료일이 모두 있으면 프로그램 상태를 사전모집 상태로 되돌림 
		if(existing.getProgramStatus() == 1 && existing.getProgramStatus() != null && 
				program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
			//사전 모집 종료일이 현재 시간 보다 큰 경우만 처리
			if(program.getRecruitEndDate().after(currentDate)) {				
				program.setProgramStatus(0);
			}
		}
				
		existing.setUpdated(new Date());
		
		//프로그램 접수인 경우 프로그램 코드 생성
		if(statusCode != null) {
			
			switch (statusCode) {
			case 5:		//개설신청 - 접수
				String programCode ="";
				Integer receiptDateSeq = programRepository.findReceiptDateSeq(existing.getUniversity().getSeq(), existing.getCourse().getSeq(), currentDateCustomStart, currentDateCustomEnd);
				if(receiptDateSeq == null) {
					receiptDateSeq = 1;
				} else {
					receiptDateSeq++;
				}
				program.setReceiptDate(currentDate);
				program.setReceiptDateSeq(receiptDateSeq);
							
				//프로그램 코드 예 : CH-I-M1-200701 (1)
				//프로그램 코드 생성 형태 (대학코드(2자리)+트랙코드(1자리)+프로그램(상)코드(1자리)+프로그램(하)코드(1~2자리)+년월일(6자리)+공백(1자리)+((1자리)+일자별순서(1~N자리))(자리1)
				programCode = program.getUniversity().getId() + "-" + program.getCourse().getId() + "-"
						+ program.getProgramParent().getParentCode().getId() + program.getProgramParent().getId() + "-"
						+ transFormat.format(currentDate).substring(2, 10).replace("-", "") + " (" + receiptDateSeq + ")";
				LOG.debug("programCode : " + programCode);
				program.setProgramCode(programCode);
				break;
			default:
				break;
			}
		}
		
		updateUtil.copyNonNullProperties(program, existing);
		// dynamic update end
		program =  programRepository.save(existing);
		programRepository.refresh(program);
		
		List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
		String programStudentList = "";
		for (int j = 0; j < programApplies.size(); j++) {
			programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
		}				
		program.setNote(programStudentList);
				
		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
				program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
		return dto;
	}

	@Override
	public ProgramDto update(String id, Program program) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		//산업체 협력 내용(기타내용) 초기화 (기타 아닌경우)
		CommonCode cooperation = null;		
		if(program.getCooperation() != null && program.getCooperation().getSeq() != null) {
			cooperation = commonCodeRepository.findBySeq(program.getCooperation().getSeq());
			if(cooperation != null && cooperation.getName()!=null && !"기타".equalsIgnoreCase(cooperation.getName())) {
				program.setCooperationName("");
			}
		}
		//사전 모집 일시 : -9시간 처리 시작---------------------------
		if(program.getRecruitStartDate() != null) {
			program.setRecruitStartDate(DateUtils.convertGMTTime(program.getRecruitStartDate(),0));
		}
		if(program.getRecruitEndDate() != null) {
			program.setRecruitEndDate(DateUtils.convertGMTTime(program.getRecruitEndDate(),0));
		}
		//사전 모집 일시 : -9시간 처리 끝---------------------------
		
		//프로그램 기간 : -9시간 처리 시작---------------------------
		if(program.getScheduleStartDate() != null) {
			program.setScheduleStartDate(DateUtils.convertGMTTime(program.getScheduleStartDate(),0));
		}
		if(program.getScheduleEndDate() != null) {
			program.setScheduleEndDate(DateUtils.convertGMTTime(program.getScheduleEndDate(),1));				
		}
		//프로그램 기간 : -9시간 처리 끝---------------------------
		
		//만족도 조사일 : -9시간 처리 시작---------------------------
		if(program.getTemplateSatisfactionStartDate() != null) {
			program.setTemplateSatisfactionStartDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionStartDate(),0));
		}
		if(program.getTemplateSatisfactionEndDate() != null) {
			program.setTemplateSatisfactionEndDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionEndDate(),0));				
		}
		//만족도 조사일 : -9시간 처리 끝---------------------------
		
		if(program.getProgramClassification() != null) {
			
			CommonCode commonCodeProgramClassification =  commonCodeRepository.findBySeq(program.getProgramClassification().getSeq());		
			if(commonCodeProgramClassification!= null) {
				//program.getBusinessProgram(commonCodeProgramClassification.getName());
				program.setBusinessProgram(commonCodeProgramClassification.getParentCode());
			}
			
		}
				
		// dynamic update start
		Program existing = programRepository.findById(id);
		if(existing.getProgramStatus() == 1) {			
			program.setProgramStatus(2);		//마감인경우 - 개설신청 상태로 변경
		}
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(program, existing);
		// dynamic update end
		program =  programRepository.save(existing);
		programRepository.refresh(program);
		
		List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
		String programStudentList = "";
		for (int j = 0; j < programApplies.size(); j++) {
			programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
		}				
		program.setNote(programStudentList);

		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
				program.getReviewStudentCount(),program.getReviewCount(),program.getProgramChangeCount());

		return dto;
	}

	
	@Override
	public void updateStatus(Date currentDate) {
		programRepository.updateStatus(currentDate);
	}
	
	@Override
	public void updateStatus(Long programSeq, Integer oriStatus, Integer changeStatus, Date currentDate) {
		
		if(currentDate == null) {
			currentDate = new Date();			
		}
		//모집정원과 현재신청인원수 비교
		Long countApply = programApplyRepository.countByProgram(programSeq);
		Integer countMember =programRepository.findBySeq(programSeq).getMemberCount();
		//접수 상태 변경의 경우
		switch (changeStatus) {
		case 0:
			if(countApply < countMember) {			
				programRepository.updateStatus(programSeq, oriStatus, changeStatus, currentDate);
			}
			break;

		//마감상태로 변경인경우
		case 1:
			if(countApply >= countMember) {			
				programRepository.updateStatus(programSeq, oriStatus, changeStatus, currentDate);
			}
			break;
		default:
			break;
		}
	}
	

	@Override
	public ProgramDto updateSatisfaction(Program program) {
		
		UpdateUtil updateUtil = new UpdateUtil();
		
		//만족도 조사일 : -9시간 처리 시작---------------------------
		if(program.getTemplateSatisfactionStartDate() != null) {
			program.setTemplateSatisfactionStartDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionStartDate(),0));
		}
		if(program.getTemplateSatisfactionEndDate() != null) {
			program.setTemplateSatisfactionEndDate(DateUtils.convertGMTTime(program.getTemplateSatisfactionEndDate(),0));				
		}
		//만족도 조사일 : -9시간 처리 끝---------------------------
	
		// dynamic update start
		Program existing = programRepository.getOne(program.getSeq());
				
		updateUtil.copyNonNullProperties(program, existing);
		// dynamic update end
		program =  programRepository.save(existing);
		programRepository.refresh(program);
		
		List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
		String programStudentList = "";
		for (int j = 0; j < programApplies.size(); j++) {
			programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
		}				
		program.setNote(programStudentList);
				
		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
				program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
		return dto;
	}

	@Transactional
	@Override
	public void delete(Long seq, Staff staff) {
		
		String jobKind ="D";
		String jsonLogData ="";
		String logData="";
		Long insertedId =-1L;		
		if(staff != null) {
			insertedId = staff.getSeq();
		}
		//programRepository.delete(seqList);
		
		//세부 프로그램 정보 삭제	
		List<Long> programPlanDetailSeqList = new ArrayList<Long>();
		
		//소요예산 정보 삭제
		List<Long> programPlanBudgetSeqList = new ArrayList<Long>();
		
		//사전모집 파일 자료 및 프로그램 계획서 자료 함께 삭제		
		List<Long> programOnlineFileSeqList = new ArrayList<Long>();
		List<Long> programPlanFileSeqList = new ArrayList<Long>();
		
		Integer result = 0;
		JobLog jobLog = null;
		
		Program program = programRepository.findBySeq(seq);
		List<ProgramPlanDetail> programPlanDetailList = program.getProgramPlanDetails();
		List<ProgramPlanBudget> programPlanBudgetList = program.getProgramPlanBudgets();		
		List<ProgramOnlineFile> programOnlineFileList = program.getProgramOnlineFiles();
		List<ProgramPlanFile> programFileList = program.getProgramPlanFiles();
		
		for (ProgramPlanDetail programPlanDetail : programPlanDetailList) {				
			programPlanDetailSeqList.add(programPlanDetail.getSeq());
		}		
		for (ProgramPlanBudget programPlanBudget : programPlanBudgetList) {				
			programPlanBudgetSeqList.add(programPlanBudget.getSeq());
		}
		for (ProgramOnlineFile programOnlineFile : programOnlineFileList) {				
			programOnlineFileSeqList.add(programOnlineFile.getSeq());
		}
		for (ProgramPlanFile programPlanFile : programFileList) {				
			programPlanFileSeqList.add(programPlanFile.getSeq());
		}
		
		//ProgramPlanSchedule 객체 삭제
		programPlanScheduleServiceImpl.deleteByProgramPlanDetailList(programPlanDetailSeqList);
		
		//ProgramPlanDetail 객체 삭제
		programPlanDetailServiceImpl.delete(programPlanDetailSeqList);
		
		//ProgramPlanBudget 객체 삭제
		programPlanBudgetServiceImpl.delete(programPlanBudgetSeqList);				
				
		//ProgramOnlineFile 객체 먼저 삭제
		programOnlineFileServiceImpl.delete(programOnlineFileSeqList);
		
		//ProgramPlanFile 객체 먼저 삭제
		programPlanFileServiceImpl.delete(programPlanFileSeqList);
		
		//Program 자료 삭제
		result =  programRepository.delete(seq);
		
		if(result > 0) {
			jobLog = new JobLog();
			ObjectMapper mapper = new ObjectMapper();
			try {
				jsonLogData = mapper.writeValueAsString(program);
			} catch (JsonProcessingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			logData = "program data delete [seq : " + seq + ", name : " + program.getName() + "] ";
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
	public Long checkDeletable(Long seq) {
		return programRepository.checkDeletable(seq);
	}

	@Override
	public ProgramDto findByProgramCode(String programCode) {
		Program program = programRepository.findByProgramCode(programCode);

		Date currentDate = new Date();
		program.setActive(false);		//온라인 신청 불가
		//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
		if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {			
			if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
				program.setActive(true);
			}
		}
		ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
				program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
				program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
				program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
				program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
				program.getMemberConditionCourse(), program.getMemberConditionDepartment(), program.getRelationName(),
				program.getCooperation(), program.getCooperationName(), program.getEtcParticipant(),
				program.getProgramClassification(), program.getBusinessProgram(), program.getAnnual(),
				program.getUniversity(), program.getCourse(), program.getCourseCode(), program.getCourseName(),
				program.getDepartment(), program.getProgramParent(), program.getApplyDate(), program.getStaff(),
				program.getCancelApplyDate(), program.getCancelApplyStaff(), program.getApproveDate(),
				program.getApproveStaff(), program.getApproveDescription(), program.getCancelApproveDate(),
				program.getCancelApproveStaff(), program.getCancelApproveDescription(), program.getReceiptDate(),
				program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
				program.getCancelReceiptDate(), program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
				program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
				program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
				program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
				program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
				program.getTemplateSatisfaction(), program.getSatisfactionCount(), program.getSatisfactionTotalPoint(),
				program.getAwardApplicable(), program.getNote(), program.getUseClass(), program.getInserted(),
				program.getInsertedId(), program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
				program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),			
				program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
		return dto;
	}

	@Override
	public List<ProgramDto> findByAnnualSeqAndProgramStatus(Long annualSeq,int programStatus) {
		List<Program> programs = programRepository.findByAnnualSeqAndProgramStatus(annualSeq,programStatus);
		List<ProgramDto> programDtos = new ArrayList<>();
		for (Program program : programs) {
			ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
					program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
					program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
					program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
					program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
					program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
					program.getRelationName(), program.getCooperation(), program.getCooperationName(),
					program.getEtcParticipant(), program.getProgramClassification(), program.getBusinessProgram(),
					program.getAnnual(), program.getUniversity(), program.getCourse(), program.getCourseCode(),
					program.getCourseName(), program.getDepartment(), program.getProgramParent(),
					program.getApplyDate(), program.getStaff(), program.getCancelApplyDate(),
					program.getCancelApplyStaff(), program.getApproveDate(), program.getApproveStaff(),
					program.getApproveDescription(), program.getCancelApproveDate(), program.getCancelApproveStaff(),
					program.getCancelApproveDescription(), program.getReceiptDate(), program.getReceiptDateSeq(),
					program.getReceiptStaff(), program.getReceiptDescription(), program.getCancelReceiptDate(),
					program.getCancelReceiptStaff(), program.getCancelReceiptDescription(), program.getProgramCode(),
					program.getProgramStatus(), program.getProgramStatusName(), program.getOldProgramCode(),
					program.getOldProgramCodePeriod(), program.getOldProgramName(), program.getPlanBudgetTotalAmount(),
					program.getActive(), program.getBudgetPlanDetail(), program.getTemplateSatisfactionStartDate(),
					program.getTemplateSatisfactionEndDate(), program.getTemplateSatisfaction(),
					program.getSatisfactionCount(), program.getSatisfactionTotalPoint(), program.getAwardApplicable(),
					program.getNote(), program.getUseClass(), program.getInserted(), program.getInsertedId(),
					program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(), program.getUpdatedIp(),program.convertToEnumMap(),
					program.getProgramChangeStatusName(),program.getChangeStatus(),
					program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
			programDtos.add(dto);
		}

		return programDtos;
	}

	@Override
	public Program findById(Long seq) {
		return programRepository.findById(seq).orElse(null);
	}

	@Override
	public List<ProgramDto> findByAnnualSeq(Long annualSeq) {
		List<Program> programs = programRepository.findByAnnualSeq(annualSeq);
		List<ProgramDto> programDtos = new ArrayList<>();
		for (Program program : programs) {
			ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(), program.getNameEn(),
					program.getTitle(), program.getBodyType(), program.getBody(), program.getRecruitStartDate(),
					program.getRecruitEndDate(), program.getScheduleStartDate(), program.getScheduleEndDate(),program.getScheduleDate(), 
					program.getDescription(), program.getProfessorName(), program.getPlace(), program.getMemberCount(),
					program.getApplyCount(), program.getChangeApplyCount(), program.getMemberConditionUniversity(),
					program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
					program.getRelationName(), program.getCooperation(), program.getCooperationName(),
					program.getEtcParticipant(), program.getProgramClassification(), program.getBusinessProgram(),
					program.getAnnual(), program.getUniversity(), program.getCourse(), program.getCourseCode(),
					program.getCourseName(), program.getDepartment(), program.getProgramParent(),
					program.getApplyDate(), program.getStaff(), program.getCancelApplyDate(),
					program.getCancelApplyStaff(), program.getApproveDate(), program.getApproveStaff(),
					program.getApproveDescription(), program.getCancelApproveDate(), program.getCancelApproveStaff(),
					program.getCancelApproveDescription(), program.getReceiptDate(), program.getReceiptDateSeq(),
					program.getReceiptStaff(), program.getReceiptDescription(), program.getCancelReceiptDate(),
					program.getCancelReceiptStaff(), program.getCancelReceiptDescription(), program.getProgramCode(),
					program.getProgramStatus(), program.getProgramStatusName(), program.getOldProgramCode(),
					program.getOldProgramCodePeriod(), program.getOldProgramName(), program.getPlanBudgetTotalAmount(),
					program.getActive(), program.getBudgetPlanDetail(), program.getTemplateSatisfactionStartDate(),
					program.getTemplateSatisfactionEndDate(), program.getTemplateSatisfaction(),
					program.getSatisfactionCount(), program.getSatisfactionTotalPoint(), program.getAwardApplicable(),
					program.getNote(), program.getUseClass(), program.getInserted(), program.getInsertedId(),
					program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(), program.getUpdatedIp(),program.convertToEnumMap(),
					program.getProgramChangeStatusName(),program.getChangeStatus(),program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
					programDtos.add(dto);
		}

		return programDtos;
	}

	@Override
	public Program updateStatus(Program program) {
		return programRepository.save(program);
	}

	@Override
	public Program save(Program program) {
		return programRepository.save(program);
	}


	
	
	
}
