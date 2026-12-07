package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.nonNull;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.ProgramApplyResp;
import com.chonnam.clu.program.dto.ProgramApplyTotalDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.StudentCount;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramApplyHopeProgramRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.StudentHopeProgramRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.services.ProgramApplyService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.satisfaction.models.SuperSatisfaction;
import com.chonnam.clu.utils.HopeProgramUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramApplyServiceImpl implements ProgramApplyService {
	
	private final Logger LOG = LogManager.getLogger(ProgramApplyServiceImpl.class);

	@Autowired
	private ProgramApplyRepository programApplyRepository;
	
	@Autowired
	private StudentServiceImpl studentServiceImpl;

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private ProgramService programService;
		
	@Autowired
	private StudentHopeProgramRepository studentHopeProgramRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private ProgramApplyHopeProgramRepository programApplyHopeProgramRepository;
	
	@Override
	public <T> T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters, Integer studentMode) {
		T t = programApplyRepository.findAll(programSeq, searchParam,parameters,studentMode);
		return t;
	}

	@Override
	public ProgramApplyDto getOneBySeq(Long seq) {
		String programApplyHopeProgramList = "";
		ProgramApply programApply =  programApplyRepository.findBySeq(seq);
		ProgramApplyDto dto = null;
		
		if(programApply!=null) {
			Program program = programApply.getProgram();
			Date currentDate = new Date();
			program.setActive(false);	//온라인 신청 불가
			
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {	
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}
			}
			programApply.setProgram(program);
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
			List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
						
			dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
					programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
					programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
					programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
					programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
					programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
					programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
					programApply.getUniversityName(), programApply.getDepartment(),
					programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
					programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
					programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
					programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
					programApply.getStatusName(), programApply.getCompletionDate(),
					programApply.getCompletionStaff(), programApply.getProgramApplyHopeProgramList(), 
					programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
					programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
					programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public List<ProgramApplyDto> getListByProgram(Long programSeq) {
		List<ProgramApply> list = programApplyRepository.findByProgram(programSeq);
		
		List<ProgramApplyDto> dtolist = new ArrayList<ProgramApplyDto>();
		
		for (int i = 0; i < list.size(); i++) {
			ProgramApply programApply = list.get(i);			
			Program program = programApply.getProgram();			
			Date currentDate = new Date();
			program.setActive(false);		//온라인 신청 불가
			
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}		
			}
			programApply.setProgram(program);
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
			
			List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
			
			ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
					programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
					programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
					programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
					programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
					programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
					programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
					programApply.getUniversityName(), programApply.getDepartment(),
					programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
					programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
					programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
					programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
					programApply.getStatusName(), programApply.getCompletionDate(),
					programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
					programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
					programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
					programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
	}
	
	@Override
	public List<ProgramApplyDto> getListByStudent(Long StudentSeq) {
		
		List<ProgramApply> list = programApplyRepository.findByStudent(StudentSeq);		
		List<ProgramApplyDto> dtolist = new ArrayList<ProgramApplyDto>();
		
		for (int i = 0; i < list.size(); i++) {
			
			ProgramApply programApply = list.get(i);			
			Program program = programApply.getProgram();			
			Date currentDate = new Date();
			program.setActive(false);		//온라인 신청 불가
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}
			}
			programApply.setProgram(program);
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
			
			List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
			ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
					programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
					programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
					programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
					programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
					programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
					programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
					programApply.getUniversityName(), programApply.getDepartment(),
					programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
					programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
					programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
					programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
					programApply.getStatusName(), programApply.getCompletionDate(),
					programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
					programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
					programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
					programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
	}
	
	@Override
	public ProgramApplyTotalDto getListByStudentPage(Long StudentSeq, SearchParam searchParam, Map<String, String> parameters) {
		
		List<ProgramApply> list = programApplyRepository.findByStudent(StudentSeq);		
		List<ProgramApplyDto> dtolist = new ArrayList<ProgramApplyDto>();
		
		int start = 0;
		int end = 0;
		
		if (searchParam != null && searchParam.getLimit() != null) { 
			int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
			start = offset;
			end = start + Integer.parseInt(searchParam.getLimit());
			if(end > list.size()) {
				end = list.size();
			}
		} else { // got not paging
			start = 0;
			end = list.size();
		}
		for (int i = start; i < end; i++) {
			
			ProgramApply programApply = list.get(i);			
			Program program = programApply.getProgram();			
			Date currentDate = new Date();
			program.setActive(false);		//온라인 신청 불가
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}
			}
			programApply.setProgram(program);
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
			
			List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
			ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
					programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
					programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
					programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
					programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
					programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
					programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
					programApply.getUniversityName(), programApply.getDepartment(),
					programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
					programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
					programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
					programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
					programApply.getStatusName(), programApply.getCompletionDate(),
					programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
					programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
					programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
					programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
			dtolist.add(dto);
		}
		
		ProgramApplyTotalDto totaldto = new ProgramApplyTotalDto(list.size(), dtolist);
		
		return totaldto;
		
		
	}
	
	@Override
	public StudentCount getStudentCountByProgram(Long programSeq) {
		
		
		StudentCount studentCount = new StudentCount();
		
		List<Long[]> count = programApplyRepository.findStudentCountByProgram(programSeq);
		
		try {
			
			studentCount.setMember(count.get(0)[0]);
			studentCount.setApply(count.get(0)[1]);
			studentCount.setOnline(count.get(0)[2]);
			studentCount.setManager(count.get(0)[3]);
			studentCount.setKindOnline(count.get(0)[4]);
			studentCount.setKindReceipt(count.get(0)[5]);
			studentCount.setKindChange(count.get(0)[6]);
			studentCount.setStatusApply(count.get(0)[7]);
			studentCount.setStatusCancel(count.get(0)[8]);		
			studentCount.setStatusComplete(count.get(0)[9]);
			studentCount.setStatusNotComplete(count.get(0)[10]);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(e.getMessage());
		}
		return studentCount;
		
	}
	
	
	public ProgramApplyDto getProgramSeqAndStudentSeq(Long programSeq, Long studentSeq) {
		ProgramApply programApply =  programApplyRepository.findByProgramSeqAndStudentSeq(programSeq, studentSeq);
		ProgramApplyDto dto = null;
		
		if(programApply!=null) {
			Program program = programApply.getProgram();
			Date currentDate = new Date();
			program.setActive(false);		//온라인 신청 불가
			//현재 날짜와 사전 모집일시 비교후 온라인 신청 가능 상태로 변경
			if(program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {
				if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
					program.setActive(true);
				}
			}
			programApply.setProgram(program);
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
			
			List<ProgramApply> programApplies = programApplyRepository.findByProgram(program.getSeq());
			String programStudentList = "";
			for (int j = 0; j < programApplies.size(); j++) {
				programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
			}				
			program.setNote(programStudentList);
			
			dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
					programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
					programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
					programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
					programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
					programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
					programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
					programApply.getUniversityName(), programApply.getDepartment(),
					programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
					programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
					programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
					programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
					programApply.getStatusName(), programApply.getCompletionDate(),
					programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
					programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
					programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
					programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
		}
		
		return dto;
	}
	
	
	//학생 개별 등록
	@Override
	public ProgramApplyDto insert(ProgramApply programApply) {
		Date currentDate = new Date();
		UpdateUtil updateUtil = new UpdateUtil();
		
		//학생 이력 정보 등록
		Student student = programApply.getStudent();
		Student existing = studentRepository.findBySeq(programApply.getStudent().getSeq());
		//이미등록된 자료인지 체크
		Long count = programApplyRepository.countByProgramAndStudent(programApply.getProgram().getSeq(), student.getSeq());
		if(count > 0) {
			return null;
		}
		programApply.setUseClass(1);
		programApply.setInserted(new Date());
		//프로그램 신청시 이력 정보 저장(학생 최신정보 -> 학생 이력 정보) 시작-------------------------------------
		programApply.setId(existing.getId());
		programApply.setRegistrationNo(existing.getRegistrationNo());            		        			
		programApply.setName(existing.getName());
		programApply.setNameEn(existing.getNameEn());
		programApply.setStudentNo(existing.getStudentNo());
		programApply.setPhone(existing.getPhone());
		programApply.setEmail(existing.getEmail());
		programApply.setMilitary(existing.getMilitary());
		programApply.setMilitaryName(existing.getMilitaryName());
		programApply.setAddress(existing.getAddress());
		programApply.setAddressDetail(existing.getAddressDetail());
		programApply.setGrade(existing.getGrade());            		        			
		programApply.setGender(existing.getGender());
		programApply.setGenderName(existing.getGenderName());
		programApply.setCourse(existing.getCourse());
		programApply.setCourseName(existing.getCourseName());
		programApply.setUniversityName(existing.getUniversityName());
		//추후 수정해야 함
		programApply.setDepartment(existing.getDepartment());
		programApply.setDepartmentName(existing.getDepartmentName());
		programApply.setMajorName(existing.getMajorName());
		programApply.setEmployment(existing.getEmployment());
		programApply.setEmploymentName(existing.getEmploymentName());
		programApply.setImageHeadShot(existing.getImageHeadShot());
		programApply.setImageSign(existing.getImageSign());
		programApply.setComment(existing.getComment());
		programApply.setApplyStatus(0);				//신청 정보 코드(0:개별신청, 1: 담당자 신청)
		programApply.setApplyKind(0);				//개설/변경신청 구분 코드(0:온라인신청, 1: 개설신청, 2: 변경신청).
		programApply.setStatus(0);					//학적상태 코드 (0:신청접수, 1:이수, 2:미이수).
		//프로그램 신청시 이력 정보 저장(학생 최신정보 -> 학생 이력 정보) 종료-------------------------------------
		
		programApply = programApplyRepository.save(programApply);
		programApplyRepository.refresh(programApply);
				
		//프로그램 신청 상태 변경-기간 마감이 끝나지 않은 자료의 경우 학생 등록시 정원 마감된 경우  접수상태(0)를  마감 상태(1) 로 변경
		programService.updateStatus(programApply.getProgram().getSeq(), 0, 1, currentDate);
		
		//프로그램이수 - 학생 참여 희망프로그램 등록 시작---------------------------------------
		List<StudentHopeProgram> studentHopeProgramList = studentHopeProgramRepository.findAllByStudentSeq(programApply.getStudent().getSeq());		
		programApplyHopeProgramRepository.delete(programApply.getSeq());
		
		for (StudentHopeProgram studentHopeProgram : studentHopeProgramList) {
			
			CommonCode hopeProgram2 = studentHopeProgram.getHopeProgram();			
			CommonCode hopeProgram = commonCodeRepository.findBySeq(studentHopeProgram.getHopeProgram().getSeq());
			ProgramApplyHopeProgram programApplyHopeProgram = new ProgramApplyHopeProgram();
			if(hopeProgram != null) {
				programApplyHopeProgram.setProgramApply(programApply);
				programApplyHopeProgram.setProgramApplyHopeProgram(hopeProgram);
				programApplyHopeProgram.setValue(studentHopeProgram.getValue());
				programApplyHopeProgram.setUseClass(1);
				programApplyHopeProgram.setInserted(new Date());
				
				programApplyHopeProgram = programApplyHopeProgramRepository.save(programApplyHopeProgram);
				programApplyHopeProgramRepository.refresh(programApplyHopeProgram);		
			}
		}
		//프로그램이수 - 학생 참여 희망프로그램 등록 종료---------------------------------------
				
//		//학생 정보 업데이트->programApply 업데이트로 처리
//		updateUtil.copyNonNullProperties(student, existing);
//		// dynamic update end
//		student = studentRepository.save(existing);
//		studentRepository.refresh(student);
		programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
		
		ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
				programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
				programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
				programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
				programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
				programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
				programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
				programApply.getUniversityName(), programApply.getDepartment(),
				programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
				programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
				programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
				programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
				programApply.getStatusName(), programApply.getCompletionDate(),
				programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
				programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
				programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
				programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());

		return dto;
	}

	//담당자 일괄 등록
	@Override
	public List<ProgramApplyDto> insertMulti(Long programSeq, List<ProgramApply> programApplies) {
		
		
		UpdateUtil updateUtil = new UpdateUtil();
		List<ProgramApplyDto> dtoList = new ArrayList<ProgramApplyDto>();

		//program seq에 의한 자료 삭제
		Integer deletedCount = programApplyRepository.deleteByProgram(programSeq); // 프로그램 참여 정보 전부 삭제 

		List<ProgramApply> changeApplyList = new ArrayList<>();

		Student student;
		
		for(ProgramApply programApply: programApplies){

			student = studentRepository.findBySeq(programApply.getStudent().getSeq());
			programApply.changeRecord(student);
			changeApplyList.add(programApply);
		}

		changeApplyList = programApplyRepository.saveAll(changeApplyList);

		List<Long> keyList = changeApplyList.stream().map(ProgramApply::getSeq).collect(Collectors.toList());

		programApplyHopeProgramRepository.deleteByProgramApplyProgramSeq(keyList);

		ProgramApplyHopeProgram programApplyHopeProgram;
		CommonCode hopeProgram;
		List<ProgramApplyHopeProgram> hopeProgramList = new ArrayList<>();

		LOG.info("here");
		for(ProgramApply programApply: changeApplyList){
			List<StudentHopeProgram> studentHopeProgramList = studentHopeProgramRepository.findAllByStudentSeq(programApply.getStudent().getSeq());

			for (StudentHopeProgram studentHopeProgram : studentHopeProgramList) {

				hopeProgram = commonCodeRepository.findBySeq(studentHopeProgram.getHopeProgram().getSeq());
				programApplyHopeProgram = new ProgramApplyHopeProgram();
				if(hopeProgram != null) {
					programApplyHopeProgram.setProgramApply(programApply);
					programApplyHopeProgram.setProgramApplyHopeProgram(hopeProgram);
					programApplyHopeProgram.setValue(studentHopeProgram.getValue());
					programApplyHopeProgram.setUseClass(1);
					programApplyHopeProgram.setInserted(new Date());

					hopeProgramList.add(programApplyHopeProgram);
				}
			}
			programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));

			ProgramApplyDto dto = programApply.toDto();

			dtoList.add(dto);
		}
		programApplyHopeProgramRepository.saveAll(hopeProgramList);
		LOG.info("finish");
		return dtoList;
		
//		UpdateUtil updateUtil = new UpdateUtil();
//		List<ProgramApplyDto> dtoList = new ArrayList<ProgramApplyDto>();
//		//Long programSeq = programApplies.get(0).getProgram().getSeq();	
//		//program seq에 의한 자료 삭제
//		Integer deletedCount = programApplyRepository.deleteByProgram(programSeq);
//		//programApplyRepository.deleteByProgram(programSeq);
//
//		LOG.info("programApply count : " + programApplies.size());
//		for (int i = 0; i < programApplies.size(); i++) {
//			ProgramApply programApply = programApplies.get(i);
//			//Student student = programApply.getStudent();
//			//Student student = studentRepository.findBySeq(programApply.getStudent().getSeq());
//			Student student = programApply.getStudent();
//			Student existing = studentRepository.findBySeq(programApply.getStudent().getSeq());
//			if (student != null
//					&& student.getSeq() != null
//					&& programApply.getProgram() != null
//					&& programApply.getProgram().getSeq() != null) {
//						
//				Long count = programApplyRepository.countByProgramAndStudent(programApply.getProgram().getSeq(), student.getSeq());
//				if(count <= 0) {
//					
//					//프로그램 신청시 이력 정보 저장(학생 최신정보 -> 학생 이력 정보)
//					programApply.setUseClass(1);
//					programApply.setInserted(new Date());
//					programApply.setId(existing.getId());
//					programApply.setRegistrationNo(existing.getRegistrationNo());            		        			
//					programApply.setName(existing.getName());
//					programApply.setNameEn(existing.getNameEn());
//					programApply.setStudentNo(existing.getStudentNo());
//					programApply.setPhone(existing.getPhone());
//					programApply.setEmail(existing.getEmail());
//					programApply.setMilitary(existing.getMilitary());
//					programApply.setMilitaryName(existing.getMilitaryName());
//					programApply.setAddress(existing.getAddress());
//					programApply.setAddressDetail(existing.getAddressDetail());
//					programApply.setGrade(existing.getGrade());            		        			
//					programApply.setGender(existing.getGender());
//					programApply.setGenderName(existing.getGenderName());
//					programApply.setCourse(existing.getCourse());
//					programApply.setCourseName(existing.getCourseName());
//					programApply.setUniversityName(existing.getUniversityName());
//					programApply.setDepartment(existing.getDepartment());
//					programApply.setDepartmentName(existing.getDepartmentName());
//					programApply.setMajorName(existing.getMajorName());
//					programApply.setEmployment(existing.getEmployment());
//					programApply.setEmploymentName(existing.getEmploymentName());
//					programApply.setImageHeadShot(existing.getImageHeadShot());
//					programApply.setImageSign(existing.getImageSign());
//					programApply.setComment(existing.getComment());
//					programApply.setApplyStatus(1);		//신청 정보 코드(0:개별신청, 1: 담당자 신청)
//					programApply.setApplyKind(1);		//개설/변경신청 구분 코드(0:온라인신청, 1: 개설신청, 2: 변경신청).
//					programApply.setStatus(0);			//학적상태 코드 (0:신청접수, 1:이수, 2:미이수).
//					
//					programApply = programApplyRepository.save(programApply);
//					programApplyRepository.refresh(programApply);
//					
//					//프로그램이수 - 학생 참여 희망프로그램 등록 시작---------------------------------------
//					List<StudentHopeProgram> studentHopeProgramList = studentHopeProgramRepository.findAllByStudentSeq(programApply.getStudent().getSeq());		
//					programApplyHopeProgramRepository.delete(programApply.getSeq());
//					
//					for (StudentHopeProgram studentHopeProgram : studentHopeProgramList) {
//						
//						CommonCode hopeProgram2 = studentHopeProgram.getHopeProgram();			
//						CommonCode hopeProgram = commonCodeRepository.findBySeq(studentHopeProgram.getHopeProgram().getSeq());
//						ProgramApplyHopeProgram programApplyHopeProgram = new ProgramApplyHopeProgram();
//						if(hopeProgram != null) {
//							programApplyHopeProgram.setProgramApply(programApply);
//							programApplyHopeProgram.setProgramApplyHopeProgram(hopeProgram);
//							programApplyHopeProgram.setValue(studentHopeProgram.getValue());
//							programApplyHopeProgram.setUseClass(1);
//							programApplyHopeProgram.setInserted(new Date());
//							
//							programApplyHopeProgram = programApplyHopeProgramRepository.save(programApplyHopeProgram);
//							programApplyHopeProgramRepository.refresh(programApplyHopeProgram);		
//						}
//					}
//					//프로그램이수 - 학생 참여 희망프로그램 등록 종료---------------------------------------
//					
////					//학생 정보 업데이트->programApply 업데이트로 처리
////					updateUtil.copyNonNullProperties(student, existing);
////					// dynamic update end
////					student = studentRepository.save(existing);
////					studentRepository.refresh(student);
//					programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
//					ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
//							programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
//							programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
//							programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
//							programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
//							programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
//							programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
//							programApply.getUniversityName(), programApply.getDepartment(),
//							programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
//							programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
//							programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
//							programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
//							programApply.getStatusName(), programApply.getCompletionDate(),
//							programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
//							programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
//							programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
//							programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
//
//					dtoList.add(dto);
//					
//					
//				}
//			}
//		}
//
//		return dtoList;
	}
	
	@Override
	public ResponseEntity<?> updateCompletition(List<Long> seqList, Staff staff, Date completionDate){
		UpdateUtil updateUtil = new UpdateUtil();
		Date currentDate = new Date();
		try {
			
			//프로그램 신청정보에서 해당 학생 정보 이수 처리		
			Integer result = programApplyRepository.updateCompletition(seqList, staff,completionDate);
			if(result >=0) {				
				return new ResponseEntity<Object>("Success Completition Prcossing [" + result + " 건] ......", HttpStatus.OK);
			} else {
				return new ResponseEntity<Object>("Error Completition Prcossing ......", HttpStatus.INTERNAL_SERVER_ERROR);					
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("CertificationPrcossing error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	

	@Override
	public ProgramApplyDto update(ProgramApply programApply) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramApply existing = programApplyRepository.getOne(programApply.getSeq());
		//existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programApply, existing);
		// dynamic update end
		programApply =  programApplyRepository.save(existing);
		programApplyRepository.refresh(programApply);
		programApply.setProgramApplyHopeProgramList(HopeProgramUtils.makeHopeProgramList("programapply", programApply.getProgramApplyHopePrograms()));
		ProgramApplyDto dto = new ProgramApplyDto(programApply.getSeq(), programApply.getProgram(),
				programApply.getStudent(), programApply.getId(), programApply.getRegistrationNo(),
				programApply.getName(), programApply.getNameEn(), programApply.getStudentNo(),
				programApply.getPhone(), programApply.getEmail(), programApply.getMilitary(),
				programApply.getMilitaryName(), programApply.getZipCode(), programApply.getAddress(),
				programApply.getAddressDetail(), programApply.getGrade(), programApply.getGender(),
				programApply.getGenderName(), programApply.getCourse(), programApply.getCourseName(),
				programApply.getUniversityName(), programApply.getDepartment(),
				programApply.getDepartmentName(), programApply.getMajorName(), programApply.getEmployment(),
				programApply.getEmploymentName(), programApply.getImageHeadShot(), programApply.getImageSign(),
				programApply.getComment(), programApply.getApplyStatus(), programApply.getApplyStatusName(),
				programApply.getApplyKind(), programApply.getApplyKindName(), programApply.getStatus(),
				programApply.getStatusName(), programApply.getCompletionDate(),
				programApply.getCompletionStaff(),  programApply.getProgramApplyHopeProgramList(), 
				programApply.getSatisfactionStatus(),programApply.getNote(), programApply.getUseClass(),
				programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
				programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
		return dto;
	}
	
	@Override
	public void delete(List<Long> seqList) {
		programApplyRepository.delete(seqList);
	}


	@Override
	public boolean satisfiedIsSubmitted(Long programSeq, Long studentSeq) {
		boolean result = false;
		ProgramApply programApply = programApplyRepository.findByProgramSeqAndStudentSeq(programSeq,studentSeq);
		if(nonNull(programApply)){
			if(nonNull(programApply.getSatisfactions())){
				List<Satisfaction> satisfactions = programApply.getSatisfactions();
				result = satisfactions.stream().map(SuperSatisfaction::getSubmitDate).anyMatch(Objects::nonNull);
				LOG.info("satisfiedIsExists(true: exists, false: not exists) : "+result);
			}
		}
		return result;
	}

	@Override
	public Map<String,Map<String,Map<String,List<ProgramApplyDto>>>> getAllBySpec(Specification<ProgramApply> specification, Pageable pageable) {

			
			Page<ProgramApply> programApplies =  programApplyRepository.findAll(specification,pageable);
			List<ProgramApplyDto> programApplyResponse = programApplies.stream().map(x->new ProgramApplyDto(x.getSeq(), x.getProgram(),
					x.getStudent(), x.getId(), x.getRegistrationNo(),
					x.getName(), x.getNameEn(), x.getStudentNo(),
					x.getPhone(), x.getEmail(), x.getMilitary(),
					x.getMilitaryName(), x.getZipCode(), x.getAddress(),
					x.getAddressDetail(), x.getGrade(), x.getGender(),
					x.getGenderName(), x.getCourse(), x.getCourseName(),
					x.getUniversityName(), x.getDepartment(),
					x.getDepartmentName(), x.getMajorName(), x.getEmployment(),
					x.getEmploymentName(), x.getImageHeadShot(), x.getImageSign(),
					x.getComment(), x.getApplyStatus(), x.getApplyStatusName(),
					x.getApplyKind(), x.getApplyKindName(), x.getStatus(),
					x.getStatusName(), x.getCompletionDate(),
					x.getCompletionStaff(),  HopeProgramUtils.makeHopeProgramList("programapply", x.getProgramApplyHopePrograms()), 
					x.getSatisfactionStatus(),x.getNote(), x.getUseClass(),
					x.getInserted(), x.getInsertedId(), x.getInsertedIp(),
					x.getUpdated(), x.getUpdatedId(), x.getUpdatedIp())).collect(Collectors.toList());


			Map<String,Map<String,Map<String,List<ProgramApplyDto>>>> applyDtoList = programApplyResponse.stream()
					.collect(
							Collectors.groupingBy(x->x.getDepartment().getUniversity().getName(),
							Collectors.groupingBy(x->x.getDepartment().getCourse().getName(),
							Collectors.groupingBy(x->x.getProgram().getName())))
			);

			String univKey="";
			String courseKey="";
			String programKey="";


			List<ProgramApplyResp.ProgramApplyReview> programApplyReviews = new ArrayList<>();

			for(Map.Entry<String,Map<String,Map<String,List<ProgramApplyDto>>>> univNameSet : applyDtoList.entrySet()){

				univKey=  univNameSet.getKey();

				Map<String,Map<String,List<ProgramApplyDto>>> univVal = univNameSet.getValue();

				for(Map.Entry<String,Map<String,List<ProgramApplyDto>>> courseSet : univVal.entrySet()){

					courseKey = courseSet.getKey();

					Map<String,List<ProgramApplyDto>> courseVal = courseSet.getValue();

					for(Map.Entry<String,List<ProgramApplyDto>> programSet : courseVal.entrySet()){

						programKey = programSet.getKey();

						List<ProgramApplyDto> programApplyDtos  = programSet.getValue();
						int count = programApplyDtos.size();

						ProgramApplyResp.ProgramApplyReview review = ProgramApplyResp.ProgramApplyReview.builder()
																	.count(count)
																	.programName(programKey)
																	.universityName(univKey)
																	.courseName(courseKey)
																	.build();
					}
				}
			}
			return applyDtoList;
	}

	@Override
	public Map<String, Object> getAllByPageAble(Pageable pageable, Long seq) {
		Page<ProgramApply> programApplies = programApplyRepository.findByStudentSeq(pageable,seq);
		Map<String,Object> rtn = new HashMap<>();
		rtn.put("total",programApplies.getTotalElements());
		rtn.put("data",programApplies.getContent());
		return rtn;
	}

	@Override
	public List<ProgramApply> saveAll(List<ProgramApply> programApplyList) {
		//존재 하지 않을시 저장
		programApplyList = programApplyList.stream().
				filter(x->!programApplyRepository.existsByProgramAndStudent(x.getProgram(),x.getStudent())).
				collect(Collectors.toList());
			
		return programApplyRepository.saveAll(programApplyList);
	}

	@Override
	public List<ProgramApply> findByProgram(Program program) {
		return programApplyRepository.findByProgram(program);
	}

	@Override
	public void deleteByProgram(Program program) {
			programApplyRepository.deleteByProgram(program);
		
	}

	@Override
	public List<ProgramApply> findByProgramOne(Program program) {
		return null;
	}

	@Override
	public List<Long> findKeyListByProgram(Program program) {
		return programApplyRepository.findByProgram(program).stream().map(ProgramApply::getSeq).collect(Collectors.toList());
	}
}