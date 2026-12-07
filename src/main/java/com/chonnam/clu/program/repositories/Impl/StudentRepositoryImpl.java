package com.chonnam.clu.program.repositories.Impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.StudentHopeProgramRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.repositories.custom.StudentRepositoryCustom;
import com.chonnam.clu.utils.HopeProgramUtils;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class StudentRepositoryImpl implements StudentRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(StudentRepositoryImpl.class);

	@Autowired
	private ProgramApplyRepository programApplyRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private StudentHopeProgramRepository studentHopeProgramRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam,Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}
	
	//학생-프로그램 조건 -프로그램 이수 내역 삭제
	@Override
	public List<String> checkDeletable(List<Long> seqList) {

		List<String> rtnIdList = new ArrayList<String>();
		Long checkCount = null;
		try {
			
			for (int i = 0; i < seqList.size(); i++) {
				checkCount =0L;
				Student student = studentRepository.findBySeq(seqList.get(i));
				if(student != null) {	
					Long count =0L;
					
					//사용자 인증 여부 체크
					if(student.getCertificationStatus() >0 ) {
						LOG.info("학생 인증  정보  count : " + count);
						checkCount +=count;
					}
					//프로그램 학생 참여 정보
					Query query = em.createQuery(
							" select count(*) from ProgramApply pa where pa.student.seq =:studentSeq ");
					query.setParameter("studentSeq", student.getSeq());
					count = (Long) query.getSingleResult();
					LOG.info("프로그램 학생 참여 정보  count : " + count);
					checkCount +=count;
					
					//학생 참여 희망 프로그램 삭제
					query = em.createQuery(
							" select count(*) from StudentHopeProgram shp where shp.student.seq =:studentSeq and shp.value=1 ");
					query.setParameter("studentSeq", student.getSeq());
					count=(Long) query.getSingleResult();
					LOG.info("학생 참여 희망 프로그램  count : " + count);
					checkCount +=count;
					LOG.info("프로그램 학생 참여 정보 + 학생 참여 희망 프로그램  count : " + checkCount);
					if (checkCount >0 ) {
						rtnIdList.add(student.getId());
					}
				}				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" deleteForce student error : "  + e.getMessage());		
		}
		
		return rtnIdList;
		
	}
		
	//학생-프로그램 조건 -프로그램 이수 내역 삭제
	@Override
	@Transactional
	public Integer deleteForce(List<Long> seqList) {
		Integer rowsDeleted = null;
		Integer count = 0;
		try {
			
			for (int i = 0; i < seqList.size(); i++) {
				Student student = studentRepository.findBySeq(seqList.get(i));
				if(student != null) {					
					//학생 참여 희망 프로그램 삭제
					Query query = em.createQuery(
							" delete StudentHopeProgram shp where shp.student.seq =:studentSeq ");
					query.setParameter("studentSeq", student.getSeq());
					rowsDeleted = query.executeUpdate();
					LOG.debug("StudentHopeProgram entities deleted: " + rowsDeleted);
					
					//학생 정보 삭제
					query = em.createQuery(
							" delete Student s where s.seq =:studentSeq ");
					query.setParameter("studentSeq", student.getSeq());
					rowsDeleted = query.executeUpdate();
					LOG.debug("Student entities deleted: " + rowsDeleted);
					count++;
				}				
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" deleteForce student error : "  + e.getMessage());
		} finally {			
			em.close();
		}
		return count;
		
	}
		
	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<Student> list = null;//
		List<StudentDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			if(parameters.get("program") == null || "".equalsIgnoreCase(parameters.get("program"))) {
				CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
				CriteriaQuery criteriaQuery = criteriaBuilder.createQuery();
				Root<Student> root = criteriaQuery.from(Student.class);//

				// Where 조건 Multi
				List<Predicate> joinAndPredicates = new ArrayList<Predicate>();
				List<Predicate> joinOrPredicates = new ArrayList<Predicate>();
				Map<String, Object> andMap = new HashMap<>();
				Map<String, Object> orMap = new HashMap<>();
				//사용여부 조건 - equal
				andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);				
				/*
				if(parameters.get("program") != null && !"".equalsIgnoreCase(parameters.get("program"))) {
					Join<Student, ProgramApply> programApply = root.join("programApply", JoinType.INNER); //left outer join
				}
				*/
				/*
				if(parameters.get("hopeProgram") != null && !"".equalsIgnoreCase(parameters.get("hopeProgram"))) {
					Join<Student, StudentHopeProgram> studentHopePrograms = root.join("studentHopePrograms", JoinType.INNER); //left outer join
					//사용여부 조건 - equal
					joinAndPredicates.add(
							criteriaBuilder.equal(studentHopePrograms.get("hopeProgram").get("useClass"), 1));
					joinAndPredicates.add(
							criteriaBuilder.like(studentHopePrograms.get("hopeProgram").get("name"), "%"+parameters.get("hopeProgram")+"%"));
				}
				*/
				//시퀀스 검색으로 변경-equal
				if(parameters.get("hopeProgram") != null && !"".equalsIgnoreCase(parameters.get("hopeProgram"))) {
					Join<Student, StudentHopeProgram> studentHopePrograms = root.join("studentHopePrograms", JoinType.INNER); //left outer join
					//사용여부 조건 - equal
					joinAndPredicates.add(
							criteriaBuilder.equal(studentHopePrograms.get("hopeProgram").get("useClass"), 1));
					joinAndPredicates.add(
							criteriaBuilder.equal(studentHopePrograms.get("hopeProgram").get("seq"), parameters.get("hopeProgram")));
				}
				
				//해당 프로그램에 대한 미 신청자만 리스트에 출력
				if(parameters.get("apply") != null && !"".equalsIgnoreCase(parameters.get("apply"))) {					
					List<Long> studentSeqList  = programApplyRepository.findStudentSeqListByProgram(Long.parseLong(parameters.get("programSeq").toString()));					
					//andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.NOT_IN, new ArrayList<>(Arrays.asList(new Long[]{ 1L, 2L, 3L })));	
					andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.NOT_IN_LONG, studentSeqList);
				}
				
				//차년도 조건-equal 
				if(parameters.get("annual") != null && !"".equals(parameters.get("annual"))){					
					andMap.put("annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
				}
				
				//대학교 조건-equal, 공통(0)인경우 조건 제거 
				if(parameters.get("university") != null && !"".equals(parameters.get("university"))){					
					andMap.put("department.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
				}
				//지원과정(트랙) 조건 - equal
				if(parameters.get("course") != null) {					
					andMap.put("department.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
				}
				//학과 조건-equal
				if(parameters.get("department") != null) {					
					andMap.put("department.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("department"));
				}
						
				//학년 조건-equal
				andMap.put("grade" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("grade"));
				//성별 조건-gender-equal
				if(parameters.get("gender") != null && !"".equalsIgnoreCase(parameters.get("gender"))) {					
					andMap.put("gender" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("gender"));
				}
				//학번 조건-like
				andMap.put("studentNo" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("studentNo"));
				//성명-name-like
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));
				//연락처-phone-like
				andMap.put("phone" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("phone"));
				//아이디-id-like
				andMap.put("id" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("id"));
				//정보동의-agreement-equal
				andMap.put("agreement" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("agreement"));	
				//희망취업처 -employment.seq-equal
				if(parameters.get("employment") != null) {
					andMap.put("employment.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("employment"));	
				}
				
				//희망취업처 상세(명칭)-employmentName-like
				andMap.put("employmentName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("employmentName"));	
				
				//인증조건 처리
				List<Integer> certificationStatusList = new ArrayList<Integer>();
				certificationStatusList.add(1);		//인증 여부 및 종류 코드-메일인증(1), 문자인증(2), 관리자 인증(3)
				certificationStatusList.add(2);			
				certificationStatusList.add(3);
				if(parameters.get("certification") != null && "no".equals(parameters.get("certification"))) {					
					orMap.put("certificationStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IS_NULL, 1);
					orMap.put("certificationStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 0);
				}
				//프로그램 신청을 위한 사용자 조회
				/*
				andMap.put("applyStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IS_NULL, parameters.get("apply"));
				*/				
				//프로그램 이름 - like
				//수정 필요
//				if(parameters.get("program") != null && !"".equalsIgnoreCase(parameters.get("program"))) {
//					LOG.info("program : "+parameters.get("program"));
//					andPredicates.add(
//							criteriaBuilder.like(root.get("program"), parameters.get("program")));
//				}

				Query queryCount = em.createQuery(QueryBuilder.getCount(criteriaBuilder, criteriaQuery, root,  searchParam, andMap, orMap, joinAndPredicates, joinOrPredicates));
				Long countResults = 0L;
				try {
					countResults = (Long) queryCount.getSingleResult();
				} catch (NoResultException nre) {
					LOG.warn("No CountResults...");
				}

				// 2)Data Query 반환-------------------------------------------------
				Query q = em.createQuery(QueryBuilder.getList(criteriaBuilder, criteriaQuery, root,  searchParam, andMap, orMap, joinAndPredicates, joinOrPredicates));
				if (searchParam.getLimit() != null) { // for paging
					int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
					q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
				} else { // got not paging
					q.setFirstResult(0);
				}

				list = q.getResultList();
				for (int i = 0; i < list.size(); i++) {
					Student student = list.get(i);
					List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
					student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
					
					StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
							student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
							student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
							student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
							student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
							student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
							student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
							student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
							student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
							student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
							student.getPasswordLastUpdated(), student.getCertificationStatus(),
							student.getCertificationStatusName(), student.getCertificationLastUpdated(),
							student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
							student.getStudentHopeProgramList(), student.getAnnual(),
							student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
							student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());

					list2.add(i, dto);
				}
				// -----------------------------------------------------------------

				rdt.setTotal(Long.parseLong(countResults.toString()));
				rdt.setData(list2);

				if (searchParam.getLimit() != null) {
					t = (T) rdt;
				} else {
					t = (T) list2;
				}

//				t = (T) rdt;

				//프로그램 검색 조건 있는경우
			} else {
				LOG.debug("parameters.get(program) : " + parameters.get("program"));
				list = new ArrayList<Student>();
				if (searchParam.getLimit() != null) {
					ResultDataOriginTable rdot = programApplyRepository.findAll(null, searchParam, parameters, 1);	//1:studentMode					
					rdt.setTotal(rdot.getTotal());


					for (Object object : rdot.getData()) {
						ProgramApplyDto programApplyDto = (ProgramApplyDto) object;
						//Student student = programApplyDto.getStudent();
						//if(programApplyDto !=null && student  != null) {
						//programApply.getStudent();
						list.add(programApplyDto.getStudent());
						//}
					}
					/*
					for (int j = 0; j < rdot.getData().size(); j++) {

						ProgramApply programApply = (ProgramApply) rdt.getData().get(j);
						//programApply.getStudent();
						list.add(programApply.getStudent());
					}
					*/
					rdt.setData(list);
					t = (T) rdt;

				} else {
					List<ProgramApplyDto> list3 = programApplyRepository.findAll(null, searchParam, parameters, 1);		//1:studentMode

					for (ProgramApplyDto programApplyDto : list3) {
						Student student = programApplyDto.getStudent();
						List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());

						StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
								student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
								student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
								student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
								student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
								student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
								student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
								student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
								student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
								student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
								student.getPasswordLastUpdated(), student.getCertificationStatus(),
								student.getCertificationStatusName(), student.getCertificationLastUpdated(),
								student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
								student.getStudentHopeProgramList(), student.getAnnual(),
								student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
								student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
						list2.add(dto);
					}

					t = (T) list2;

				}
			}


		} catch (NoResultException e) {
			System.out.println("NoResultException");
			// LOG.warn("NoResultException", e);
			return null;

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			System.out.println("Exception");
			e.printStackTrace();
			// LOG.error("Exception", e);
			return null;
		} catch(Exception e) {
			e.printStackTrace();
		}
		return t;
	}
	
	 //학생 참여 희망 프록그램 선택 여부 값을 프로그램 목록 리스트(사업이름+프로그램(하))에 반환
    public List<CommonCode> makeStudentHopeProgramSeq(List<StudentHopeProgram> studentHopePrograms) {
    	List<Long> studentHopeProgramSeqs = null;
    	List<CommonCode> programList = null;
    	List<CommonCode> programChildList = null;
    	try {
    		studentHopeProgramSeqs = new ArrayList<Long>();
    		programList= commonCodeRepository.findByProgramCodeList();
    		
    		for (CommonCode program : programList) {    	
    			programChildList = program.getChilds();    			
    			for (CommonCode programChild : programChildList) {   
    				
    				for (StudentHopeProgram studentHopeProgram : studentHopePrograms) {        				
        				if(programChild.getSeq() == studentHopeProgram.getHopeProgram().getSeq()) {    					
        					//studentHopeProgramSeqs.add(studentHopeProgram.getHopeProgram().getSeq());
        					programChild.setValue(1);
        				}
        			}
    			}    			
			}   		
    		
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("makeStudentHopeProgramSeq error : " + e.getMessage());
		}    	
    	return programList;
    }  
}


