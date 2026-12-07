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
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.custom.ProgramApplyRepositoryCustom;
import com.chonnam.clu.utils.HopeProgramUtils;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class ProgramApplyRepositoryImpl implements ProgramApplyRepositoryCustom {
	
	private final Logger LOG = LogManager.getLogger(ProgramApplyRepositoryImpl.class);

	@Autowired
	private ProgramApplyRepository programApplyRepository;

	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters, Integer studentMode) {
		T t = getAll(programSeq, searchParam,parameters,studentMode);
		return t;
	}
	
	private <T> T getAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters, Integer studentMode) {
		// TODO Auto-generated method stub
		T t = null;
		List<ProgramApply> list = null;//
		List<ProgramApplyDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			
			String programName = "";
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			if(programSeq != null) {
				andMap.put("program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, programSeq);
			}
			
			if(studentMode != null && studentMode == 1) {					
				//학생 - 대학교 조건-equal
				if(parameters != null && parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {
					andMap.put("student.department.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
				}
				
				//학생 - 지원과정(트랙) 조건 - equal
				if(parameters != null && parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {									
					andMap.put("student.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
				}
				
			} else {
				
				//차년도 조건-equal
				if(parameters != null && parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {
					andMap.put("program.annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
				}				
				
				//프로그램 - 대학교 조건-equal
				if(parameters != null && parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {
					andMap.put("program.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
				}
				
				//프로그램 - 지원과정(트랙) 조건 - equal
				if(parameters != null && parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {				
					andMap.put("program.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
				}
			}	
			
			//학과 조건-equal
			if(parameters != null && parameters.get("department") != null && !"".equalsIgnoreCase(parameters.get("department"))) {				
				andMap.put("student.department.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("department"));
			}
			
			//성별 조건-gender-equal
			if(parameters != null && parameters.get("gender") != null && !"".equalsIgnoreCase(parameters.get("gender"))) {
				andMap.put("student.gender" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("gender"));
			}
			
			//학번 조건-like
			if(parameters != null && parameters.get("studentNo") != null && !"".equalsIgnoreCase(parameters.get("studentNo"))) {				
				andMap.put("student.studentNo" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("studentNo"));
			}
			
			//성명-name-like
			if(parameters != null && parameters.get("name") != null && !"".equalsIgnoreCase(parameters.get("name"))) {				
				andMap.put("student.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));
			}
			
			//연락처-phone-like
			if(parameters != null && parameters.get("phone") != null && !"".equalsIgnoreCase(parameters.get("phone"))) {
				andMap.put("student.phone" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("phone"));
			}
			
			//아이디-id-like
			if(parameters != null && parameters.get("id") != null && !"".equalsIgnoreCase(parameters.get("id"))) {
				andMap.put("student.id" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("id"));
			}
			
			//정보동의-agreement-equal
			if(parameters != null && parameters.get("agreement") != null && !"".equalsIgnoreCase(parameters.get("agreement"))) {
				andMap.put("student.agreement" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("agreement"));
			}
			
			//프로그램-이름-like
			if(parameters != null && parameters.get("program") != null && !"".equalsIgnoreCase(parameters.get("program"))) {
				andMap.put("program.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("program"));
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, ProgramApply.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				System.out.println("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, ProgramApply.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam != null && searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				ProgramApply programApply = list.get(i);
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
						programApply.getCompletionStaff(), programApply.getProgramApplyHopeProgramList(), 
						programApply.getSatisfactionStatus(), programApply.getNote(), programApply.getUseClass(),
						programApply.getInserted(), programApply.getInsertedId(), programApply.getInsertedIp(),
						programApply.getUpdated(), programApply.getUpdatedId(), programApply.getUpdatedIp());
				list2.add(i, dto);
			}
			// -----------------------------------------------------------------
			LOG.debug("ProgramApply Result list.size() : " + list.size());

			rdt.setTotal(Long.parseLong(countResults.toString()));
			rdt.setData(list2);

			if (searchParam != null && searchParam.getLimit() != null) {
				t = (T) rdt;
			} else {
				t = (T) list2;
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
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return t;
	}
	
	//학생-프로그램 조건 -프로그램 이수 내역 삭제
	@Override
	@Transactional
	public Integer deleteByProgram(Long programSeq) {
		Integer rowsDeleted = null;
		try {
			
			//프로그램 이수 참여 희망 프로그램 정보 삭제
			Query query = em.createQuery(
					" delete ProgramApplyHopeProgram pahp where pahp.programApply.seq in ( select pa from ProgramApply pa where pa.program.seq =:programSeq and pa.applyStatus = 1 ) ");
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.info("ProgramApplyHopeProgram entities deleted: " + rowsDeleted);
			
		
			
			//프로그램 이수 정보 삭제
			//applyStatus 가 담당자 신청인경우(1)
			query = em.createQuery(" delete ProgramApply pa where pa in ( select pas from ProgramApply pas where pas.program.seq =:programSeq ) and pa.applyStatus = 1 " );
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.info("entities deleted: " + rowsDeleted);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" delete programApply error : "  + e.getMessage());
		} finally {			
			em.close();
		}
		return rowsDeleted;
	}

	//학생-프로그램 조건 -프로그램 이수 내역 삭제
	@Override
	@Transactional
	public Integer deleteByStudentAndProgram(Long studentSeq, Long programSeq) {
		Integer rowsDeleted = null;
		try {
			
			ProgramApply programApply = programApplyRepository.findByProgramSeqAndStudentSeq(programSeq, studentSeq);
			
			//프로그램 이수 참여 희망 프로그램 정보 삭제
			Query query = em.createQuery(
					" delete ProgramApplyHopeProgram pa where pa.programApply.seq =:programApplySeq ");
			query.setParameter("programApplySeq", programApply.getSeq());
			rowsDeleted = query.executeUpdate();
			LOG.debug("ProgramApplyHopeProgram entities deleted: " + rowsDeleted);
						
			//프로그램 이수 정보 삭제
			query = em.createQuery(
					" delete ProgramApply pa where pa.student.seq =:studentSeq and pa.program.seq =:programSeq ");
			query.setParameter("studentSeq", studentSeq);
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.debug("ProgramApply entities deleted: " + rowsDeleted);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" delete programApply error : "  + e.getMessage());
		} finally {			
			em.close();
		}
		return rowsDeleted;
	}
}

