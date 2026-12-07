package com.chonnam.clu.program.services.Impl;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.persistence.PersistenceException;
import javax.transaction.Transactional;

import com.chonnam.clu.program.services.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.services.ProgramChangeFileService;
import com.chonnam.clu.file.services.ProgramPlanFileService;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramChangeVO.Budget;
import com.chonnam.clu.program.dto.ProgramChangeVO.History;
import com.chonnam.clu.program.dto.ProgramChangeVO.Period;
import com.chonnam.clu.program.dto.ProgramChangeVO.Schedule;
import com.chonnam.clu.program.dto.ProgramChangeVO.StudentVO;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.ProgramPlanSchedule;
import com.chonnam.clu.program.models.Student;


@Service
public class CombineServiceImpl implements CombineService {

	
	private static Logger LOG = LogManager.getLogger(CombineServiceImpl.class);
	
	@Autowired
	private ProgramService programService;
	
	@Autowired
	private ProgramChangeService programChangeService;
	
	@Autowired
	private ProgramApplyService programApplyService;
	
	@Autowired
	private ProgramPlanBudgetService budgetService;
	
	@Autowired
	private ProgramPlanScheduleService scheduleService;
	
	@Autowired
	private ProgramPlanDetailService programPlanDetailService;
	
	@Autowired
	private ProgramChangeFileService programChangeFileService;
	
	@Autowired
	private ProgramPlanFileService programPlanFileService;
	
	@Autowired
	private ModelConvertService convertService;

	@Autowired
	private ProgramApplyHopeProgramService programApplyHopeProgramService;


	
	@Override
	@Transactional
	public boolean update(History history, final Program program,ProgramChange programChange) {
	
		try {
			List<Long> programApplySeqList = programApplyService.findKeyListByProgram(program);  //해당 프로그램에 참여한 (학생+프로그램) SEQ 리스트

			programApplyHopeProgramService.deleteByProgramApply(programApplySeqList);
			programApplyService.deleteByProgram(program);

			List<ProgramApply> programApplies = history.studentToProgramApplies(program);
			List<ProgramPlanBudget> programPlanBudgetList = history.budgetsToProgramPlanBudgets(program);
			List<ProgramPlanSchedule> schedules = history.scheduleToProgramPlanSchedules();

			List<Schedule> scheduleList = history.getSchedules();

			isAlloc(scheduleList);

			programApplyService.saveAll(programApplies);
			budgetService.insertMulti(programPlanBudgetList);
			scheduleService.insertMulti(schedules);		

			programService.update(program, null);
			Program forUptChangeStatus = programService.findById(program.getSeq());
			
			forUptChangeStatus.toChangeAllow();
			
			programService.save(forUptChangeStatus);
			
			programChange.toChangeAllow();
			programChangeService.update(programChange);

			return true;
			
		}catch(PersistenceException e) {
			e.printStackTrace();
			return false;
		}
	}

	private void isAlloc(List<Schedule> scheduleList) {
		if(scheduleList !=null && scheduleList.size() >0) {
			updateSchedule(scheduleList);
		}
	}

	private void updateSchedule(List<Schedule> scheduleList) {
		ProgramPlanDetail programPlanDetail = scheduleList.get(0).getProgramPlanDetail();
		programPlanDetailService.updateWithoutRefresh(programPlanDetail);
	}

	@Transactional
	@Override
	public boolean updateFiles(Program program, ProgramChange programChange) {
		
		
		List<ProgramPlanFile> forDeleteFiles = programPlanFileService.findByProgram(program);

		NotNullThenDelete(forDeleteFiles);

		List<ProgramChangeFile> programChangeFiles = programChangeFileService.findByProgramChange(programChange);

		List<ProgramPlanFile> forSaveFiles = convertService.toProgramPlanFile(programChangeFiles);

		assignOrnerProgram(program, forSaveFiles);

		programPlanFileService.saveAll(forSaveFiles);

		return true;
	}

	private void assignOrnerProgram(Program program, List<ProgramPlanFile> forSaveFiles) {
		for(ProgramPlanFile forSaveFile: forSaveFiles) {
				forSaveFile.setProgram(program);
		}
	}

	private void NotNullThenDelete(List<ProgramPlanFile> forDeleteFiles) {
		if(forDeleteFiles.size()>0) {
			List<Long> forDeleteSeqList = forDeleteFiles.stream().filter(Objects::nonNull).map(ProgramPlanFile::getSeq).collect(Collectors.toList());
			programPlanFileService.delete(forDeleteSeqList);
		}
	}


	@Override
	public ProgramChangeVO makeHistoryData(Program program) {
		

		List<ProgramApply> programApplies = programApplyService.findByProgram(program);
		List<Student> students = programApplies.stream().map(ProgramApply::getStudent).collect(Collectors.toList());

		List<ProgramChangeVO.StudentVO> studentViews = students.stream().map(Student::toView).collect(Collectors.toList());
		List<ProgramChangeVO.Budget> budgets = budgetService.findByProgram(program);

		List<ProgramPlanDetailDto> planDetails = programPlanDetailService.getListByProgram(program.getSeq());

		Long detailSeq=-1L;
		if(planDetails.size()!=0) {
			detailSeq = planDetails.get(0).getSeq();
		}
		
		List<ProgramChangeVO.Period> periods =  planDetails.stream().map(ProgramPlanDetailDto::toDto).collect(Collectors.toList());
		List<ProgramPlanSchedule> scheduleList = scheduleService.findByProgramPlanDetail(detailSeq);
		List<ProgramChangeVO.Schedule> schedules = scheduleList.stream().map(ProgramPlanSchedule::toDto).collect(Collectors.toList());

		History history = History.builder().program(program).budgets(budgets).students(studentViews).periods(periods).schedules(schedules).build();
		return ProgramChangeVO.builder().history(history).reason("-").program(program).build();
	}

	
	
	
	
	
}
