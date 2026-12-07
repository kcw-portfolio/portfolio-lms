package com.chonnam.clu.program.controllers;

import static java.util.Objects.isNull;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.program.dto.CompareModel;
import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramChangeVO.Budget;
import com.chonnam.clu.program.dto.ProgramChangeVO.History;
import com.chonnam.clu.program.dto.ProgramChangeVO.Period;
import com.chonnam.clu.program.dto.ProgramChangeVO.Schedule;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.program.services.HistoryStatusService;
import com.chonnam.clu.program.services.ProgramChangeService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.program.services.Impl.HistoryChangeFactory;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import com.chonnam.clu.utils.exception.AlreadyExistsException;
import com.chonnam.clu.utils.exception.ChangeStatusException;
import com.chonnam.clu.utils.exception.NotFoundElementException;
import com.chonnam.clu.utils.exception.NullParamException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import lombok.RequiredArgsConstructor;

/* 
 * 
 * author: 최지영
 * content: 프로그램 변경 작업
 */
@RestController
@RequestMapping("/api/programchanges")
@RequiredArgsConstructor
public class ProgramChangeController {

	private final Logger LOG = LogManager.getLogger(ProgramChangeController.class);

	private final ProgramChangeService programChangeService;

	private final ProgramRepository programRepository;
	
	private final StudentService studentService;
	
	private final HistoryChangeFactory historyChangeFactory;
	
	private final CommonCodeService codeService;
	
	@GetMapping
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programChangeService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}

	@GetMapping("/{seq}")
	public ResponseEntity<Object> getOneBySeq(@PathVariable Long seq) {

		try {

			ProgramChangeVO vo = programChangeService.getOneBySeq(seq).toView();
			vo.getHistory().getStudents().forEach(student->{
				LOG.info(student.toString());
			});;
			return new ResponseEntity<>(vo,HttpStatus.OK);
		} catch (JsonProcessingException e) {
			return new ResponseEntity<>(e.getMessage().toString(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/recent/{programSeq}")
	public ProgramChangeVO recent(@PathVariable Long programSeq) {
		return programChangeService.findRecentDataNotFirstDegree(programSeq);
	}


	@GetMapping("/check/{programSeq}")
	public Boolean checkUp(@PathVariable Long programSeq){
		Integer status = programRepository.findById(programSeq).orElseThrow(NotFoundElementException::new).getProgramStatus();
		return status==5;
	}

	/*
			변경 요청
	 */
	@PostMapping
	public ResponseEntity<Object> insert(HttpServletRequest req, @RequestBody ProgramChangeVO vo) {

		History history = vo.getHistory();
		Long programKey = history.getProgram().getSeq();
		
		List<Long> studentSeqList = history.getStudents().stream().map(ProgramChangeVO.StudentVO::getSeq).collect(Collectors.toList());
		List<StudentDto> studentList  = studentService.findByStudentSeqList(studentSeqList);
		List<ProgramChangeVO.StudentVO> studentViews = studentList.stream().map(StudentDto::toVO).collect(Collectors.toList());
		
		history.setStudents(studentViews);
		
		for (Budget b : history.getBudgets()) {
			b.appendProgramPlanBudgetCode(codeService.findBySeqOrigin(b.getProgramPlanBudget().getSeq()));
			b.calculateSum();
		}
		
		List<Period> periods = history.getPeriods();
		List<Schedule> schedules = history.getSchedules();


		if (schedules.size() > 0) {
			for (Schedule s : schedules) {
				ProgramPlanDetail programPlanDetail = s.getProgramPlanDetail();
				programPlanDetail.applyContentFromPeriod(periods);
			}
		}

		Program program = programRepository.findById(programKey).orElseThrow(NotFoundElementException::new);
		
		// 변경 요청 상태가 null이거나 전에 요청된 변경 정보가 접수 되었을때만 허용
		if (program.getChangeStatus() !=null && program.getChangeStatus()!=ChangeStatus.CHANGE_ALLOW.getStatus()) {
			throw new ChangeStatusException();
		}
		
		programChangeService.appendProgramContent(vo); // seq로 받은 값들을 각각 DB에서 찾아 상세내용 셋팅
		programChangeService.appendBudgetPlanDetail(vo); // budgetPlanDetail(예산) 값 셋팅
		
		
		try {
			ProgramChange programChange = vo.toEntity();
			return new ResponseEntity<>(programChangeService.notExistsProcessingProgramThenSave(program, programChange),HttpStatus.OK); // 변경 요청 정보가 존재 할시 실행 하지 않음 
		} catch (JsonProcessingException e) {
			return new ResponseEntity<>(e.getMessage().toString(), HttpStatus.CONFLICT);
		} catch (AlreadyExistsException e) {
			return new ResponseEntity<>(e.toString(), HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping
	public ProgramChangeDto update(HttpServletRequest req, @RequestBody ProgramChange programChange) {
		
		String clientIp = NetWorkUtils.getClientIp(req);
		programChange.setUpdatedIp(clientIp);
		return programChangeService.update(programChange);
	}

	@PutMapping("/ids/{id}")
	public ProgramChangeDto update(HttpServletRequest req, @PathVariable String id,@RequestBody ProgramChange programChange) {
		
		String clientIp = NetWorkUtils.getClientIp(req);
		programChange.setUpdatedIp(clientIp);
		return programChangeService.update(id, programChange);
	}

	@GetMapping("/sublist/{programSeq}")
	public List<ProgramChangeDto.SubList> findSubList(@PathVariable("programSeq") Long programSeq) {

		Program program = programRepository.findById(programSeq).orElseThrow( NotFoundElementException::new );
		return programChangeService.findByProgram(program);
	}

	@GetMapping("/compare")
	public CompareModel compareWith(@RequestParam Map<String, String> compareMap) throws JsonMappingException, JsonProcessingException {

		if (isNull(compareMap.get("origin")) || isNull(compareMap.get("target"))) {
			throw new NullParamException();
		}

		Long origin = Long.parseLong(compareMap.get("origin"));
		Long target = Long.parseLong(compareMap.get("target"));

		ProgramChange originModel = programChangeService.findById(origin)
				.orElseThrow(NotFoundElementException::new);
		
		
		ProgramChange targetModel = programChangeService.findById(target)
				.orElseThrow(NotFoundElementException::new);

		ProgramChangeVO originVO = originModel.toDto().toView();
		ProgramChangeVO targetVO = targetModel.toDto().toView();

		return CompareModel.builder().origin(originVO).target(targetVO).build();
	}

	/*
	 * HistoryStatusSevice
	 *  -> ChangeAcceptService (구현체) 
	 *  -> ChangeAllowService (구현체)
	 *
	 *  -> ChangeDenyService (구현체)
	 *  -> ChangeRejectService(구현체)
	 */
	
	@PostMapping("/status/{seq}/{status}")
	public boolean changeStatus(@PathVariable("seq") final Long seq,@PathVariable("status") final Integer status) {
		
		if(isNull(seq) || isNull(status)) {
			throw new NullParamException();
		}
		
		ChangeStatus changeStatus = ChangeStatus.getStatusType(status);
		
		HistoryStatusService historyStatusService = historyChangeFactory.getTypes(changeStatus);
		return historyStatusService.change(seq);
	
	}

}
