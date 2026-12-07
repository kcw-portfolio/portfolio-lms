package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.nonNull;

import java.util.*;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hamcrest.core.IsNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetBackedTransactionSynchronization;
import org.springframework.stereotype.Service;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.ProgramChangeRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.program.services.CourseService;
import com.chonnam.clu.program.services.ProgramChangeService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.UniversityService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import com.chonnam.clu.utils.exception.AlreadyExistsException;
import com.chonnam.clu.utils.exception.ChangeStatusException;
import com.chonnam.clu.utils.exception.NotFoundElementException;
import com.fasterxml.jackson.core.JsonProcessingException;

@Service
public class ProgramChangeServiceImpl implements ProgramChangeService {

	private final Logger LOG = LogManager.getLogger(ProgramChangeServiceImpl.class);

	@Autowired
	private ProgramChangeRepository programChangeRepository;

	@Autowired
	private ProgramRepository programRepository;

	@Autowired
	ProgramService programService;

	@Autowired
	UniversityService universityService;

	@Autowired
	CommonCodeService commonCodeService;

	@Autowired
	CourseService courseService;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programChangeRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramChangeDto getOneById(String id) {
		ProgramChange programChange = programChangeRepository.findById(id);
		return programChange.toDto();

	}

	@Override
	public ProgramChangeDto getOneBySeq(Long seq) {

		ProgramChange programChange = programChangeRepository.getOne(seq);
		ProgramChangeDto dto = null;

		LOG.info("ProgramChange is not Null");
		dto = programChange.toDto();
		LOG.info("seq: :" + seq);
		return dto;
	}

	@Override
	public ProgramChangeDto notExistsProcessingProgramThenSave(Program program, ProgramChange programChange)
			throws AlreadyExistsException {

		ProgramChangeDto dto;
		boolean exists = existsChangeProcessingProgram(program);
		if (exists) {
			throw new AlreadyExistsException();
		}
			
		programChange.setUpdated(new Date());
		programChange.setDegree(findNextDegreeByProgram(program));
		programChange.currentProgram(program);
		programChange.toChangeRequest();

		dto = insert(programChange);
		program.toChangeRequest();

		programRepository.save(program);
		return dto;
	}

	@Override
	public ProgramChangeDto insert(ProgramChange programChange) {
		programChange.setUseClass(1);
		programChange.setInserted(new Date());
		programChange = programChangeRepository.save(programChange);
	
		return programChange.toDto();
	}

	@Override
	public ProgramChangeDto update(ProgramChange programChange) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		
		LOG.info("programChange.getChangeStatus()1:"+programChange.getChangeStatus());
		
		ProgramChange existing = programChangeRepository.getOne(programChange.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programChange, existing);
		
		LOG.info("programChange.getChangeStatus()2:"+existing.getChangeStatus());
		// dynamic update end
		programChange = programChangeRepository.save(existing);
		//programChangeRepository.refresh(programChange);
		LOG.info("programChange.getChangeStatus()3:"+programChange.getChangeStatus());
		return programChange.toDto();

	}

	@Override
	public ProgramChangeDto update(String id, ProgramChange programChange) {
		
		UpdateUtil updateUtil = new UpdateUtil();
		ProgramChange existing = programChangeRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programChange, existing);
		programChange = programChangeRepository.save(existing);
		programChangeRepository.refresh(programChange);

		return programChange.toDto();
	}

	@Override
	public void delete(List<Long> seqList) {
		programChangeRepository.delete(seqList);
	}

	@Override
	public Integer findNextDegreeByProgram(Program program) {
		// TODO Auto-generated method stub
		return programChangeRepository.findNextDegreeByProgram(program);
	}

	@Override
	public boolean existsChangeProcessingProgram(Program program) {
		return programRepository.existsBySeqAndChangeStatusIn(program.getSeq(), ProgramChange.changeImpossibleList);
	}

	@Override
	public List<ProgramChangeVO> findCompareList(List<Long> seqList) {

		List<ProgramChange> programChangeList = programChangeRepository.findAllById(seqList);
		for (ProgramChange pc : programChangeList) {

			String history = pc.getHistory();
			try {
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	
	
	@Transactional
	@Override
	public void delete(ProgramChange programChange) {
		programChangeRepository.deleteById(programChange.getSeq());
		
	}

	@Override
	public List<ProgramChangeDto.SubList> findByProgram(Program program) {

		ChangeStatus status = ChangeStatus.CHANGE_ALLOW;
		Integer satusInteger = status.getStatus(); // 승인

		Comparator<ProgramChange> compare = Comparator.comparingLong(ProgramChange::getSeq);
		
		List<ProgramChange> programChangeList = programChangeRepository.findProgramChangeByProgramAndStatus(program.getSeq(),satusInteger);
		programChangeList.sort(compare);

		return programChangeList.stream().
								filter(Objects::nonNull).
								map(ProgramChange::toModalList).
								collect(Collectors.toList());

	}

	/*
	 * 변경 승인
	 */
	@Override
	public boolean changeStatus(Long seq) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Optional<ProgramChange> findById(Long seq) {
		return programChangeRepository.findById(seq);
	}

	@Override
	public void appendProgramContent(ProgramChangeVO vo) {

		University university = universityService.findBySeq(vo.universitySeq());
		Course course = courseService.findBySeqOrigin(vo.courseSeq()).orElseThrow( NotFoundElementException::new );

		CommonCode programClassification = commonCodeService.findBySeqOrigin(vo.classificationSeq());
		CommonCode programParent = commonCodeService.findBySeqOrigin(vo.programParentSeq());
		CommonCode cooperation = commonCodeService.findBySeqOrigin(vo.cooperationSeq());

		vo.getHistory().getProgram().setUniversity(university);
		vo.getHistory().getProgram().setCourse(course);
		vo.getHistory().getProgram().setProgramParent(programParent);
		vo.getHistory().getProgram().setCooperation(cooperation);
		vo.getHistory().getProgram().setProgramClassification(programClassification);

	}

	@Override
	public void statusChange(Long seq) {
		Program program = programRepository.findById(seq).orElseThrow( NotFoundElementException::new );

	}

	@Override
	public ProgramChangeDto findTop1Dto() {
		
		ProgramChange programChange = programChangeRepository.findTop1ByOrderBySeqDesc()
				.orElseThrow( NotFoundElementException::new );
		
		return programChange.toDto();
	}

	@Override
	public ProgramChange findTop1origin() {
		return programChangeRepository.findTop1ByOrderBySeqDesc()
				.orElseThrow( NotFoundElementException::new );
	}

	@Override
	public ProgramChange findTop1ByProgramByOrderBySeqDesc(Program program) {
		return programChangeRepository.findTopByProgramOrderBySeqDesc(program);
	}

	@Override
	public ProgramChangeVO findRecentDataByProgram(Long programSeq) {
		
		Program program = programRepository.findById(programSeq).orElseThrow( NotFoundElementException::new );
		ProgramChange programChange = programChangeRepository.findLimit1ByProgram(program);
		ProgramChangeVO vo = null;
		if(programChange == null) {
			throw new NotFoundElementException();
		}	
		
		try {
			vo =  programChange.toDto().toView();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return vo;

	}

	@Override
	public ProgramChangeVO findRecentDataNotFirstDegree(Long programSeq) {
		
		Program program = programRepository.findById(programSeq).orElseThrow( NotFoundElementException::new );
		
		ProgramChange programChange = programChangeRepository.findLimit1ByProgramAndDegreeIsNot(program);
		
		ProgramChangeVO vo = null;
		if(programChange == null) {
			throw new NotFoundElementException();
		}	
		
		try {
			vo =  programChange.toDto().toView();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return vo;

	}

	@Override
	public void appendBudgetPlanDetail(ProgramChangeVO vo) {
		
		Program program = programRepository.findById(vo.getHistory().getProgram().getSeq()).orElseThrow( NotFoundElementException::new );
		vo.getHistory().getProgram().setBudgetPlanDetail(program.getBudgetPlanDetail());
		
	}

	
	
	
	
	
}
