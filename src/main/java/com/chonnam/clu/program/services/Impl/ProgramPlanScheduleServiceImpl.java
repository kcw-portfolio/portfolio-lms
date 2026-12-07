package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ScheduledExecutorFactoryBean;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramChangeVO.Schedule;
import com.chonnam.clu.program.dto.ProgramPlanBudgetDto;
import com.chonnam.clu.program.dto.ProgramPlanScheduleDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.models.ProgramPlanSchedule;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.ProgramPlanScheduleRepository;
import com.chonnam.clu.program.services.ProgramPlanScheduleService;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramPlanScheduleServiceImpl implements ProgramPlanScheduleService {
	
	private final Logger LOG = LogManager.getLogger(ProgramPlanScheduleServiceImpl.class);

	@Autowired
	private ProgramPlanScheduleRepository programPlanScheduleRepository;

	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programPlanScheduleRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramPlanScheduleDto getOneById(String id) {
		ProgramPlanSchedule programPlanSchedule =  programPlanScheduleRepository.findById(id);
		
		ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
				programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
				programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
				programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
				programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
				programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
				programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
				programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
		return dto;
	}
	

	@Override
	public ProgramPlanScheduleDto getOneBySeq(Long seq) {
		ProgramPlanSchedule programPlanSchedule =  programPlanScheduleRepository.getOne(seq);
		ProgramPlanScheduleDto dto = null;
		
		if(programPlanSchedule!=null) {
		
			dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
					programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
					programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
					programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
					programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
					programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
					programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
					programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public List<ProgramPlanScheduleDto> getListByProgram(Long programPlanDetailSeq) {
		
		List<ProgramPlanSchedule> list = programPlanScheduleRepository.findByProgram(programPlanDetailSeq);
		
		List<ProgramPlanScheduleDto> dtoList = new ArrayList<ProgramPlanScheduleDto>();
		
		for (int i = 0; i < list.size(); i++) {
			ProgramPlanSchedule programPlanSchedule = list.get(i);
			ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
					programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
					programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
					programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
					programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
					programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
					programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
					programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
			dtoList.add(dto);
		}

		return dtoList;
	}
		
	@Override
	public List<ProgramPlanScheduleDto> insertMulti(List<ProgramPlanSchedule> programPlanSchedules) {

		List<ProgramPlanScheduleDto> dtoList = new ArrayList<ProgramPlanScheduleDto>();

		if(programPlanSchedules.size()>0) {

			Long programPlanDetailSeq = programPlanSchedules.get(0).getProgramPlanDetail().getSeq();

			//ProgramPlanDetail seq 에 의한 자료 삭제
			programPlanScheduleRepository.deleteByProgramPlanDetailSeq(programPlanDetailSeq);

			for (int i = 0; i < programPlanSchedules.size(); i++) {
				ProgramPlanSchedule programPlanSchedule = programPlanSchedules.get(i);
				if (programPlanSchedule.getStartDate() != null
						&& programPlanSchedule.getStartTime() != null
						&& programPlanSchedule.getDescription() != null) {
					programPlanSchedule.setUseClass(1);
					programPlanSchedule.setInserted(new Date());

					//일정 : -9시간 처리 시작---------------------------
					if(programPlanSchedule.getStartDate() != null) {
						programPlanSchedule.setStartDate(DateUtils.convertGMTTime(programPlanSchedule.getStartDate(),0));
					}
					//일정 : -9시간 처리 끝---------------------------
					
					programPlanSchedule = programPlanScheduleRepository.save(programPlanSchedule);
					//programPlanScheduleRepository.refresh(programPlanSchedule);

					ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
							programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
							programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
							programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
							programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
							programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
							programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
							programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());

					dtoList.add(dto);
				}
			}
		}

		return dtoList;
	}
	
	@Override
	public ProgramPlanScheduleDto insert(ProgramPlanSchedule programPlanSchedule) {
		programPlanSchedule.setUseClass(1);
		programPlanSchedule.setInserted(new Date());
		//일정 : -9시간 처리 시작---------------------------
		if(programPlanSchedule.getStartDate() != null) {
			programPlanSchedule.setStartDate(DateUtils.convertGMTTime(programPlanSchedule.getStartDate(),0));
		}
		//일정 : -9시간 처리 끝---------------------------
		programPlanSchedule = programPlanScheduleRepository.save(programPlanSchedule);
		programPlanScheduleRepository.refresh(programPlanSchedule);
		
		ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
				programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
				programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
				programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
				programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
				programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
				programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
				programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramPlanScheduleDto update(ProgramPlanSchedule programPlanSchedule) {
		UpdateUtil updateUtil = new UpdateUtil();
		//일정 : -9시간 처리 시작---------------------------
		if(programPlanSchedule.getStartDate() != null) {
			programPlanSchedule.setStartDate(DateUtils.convertGMTTime(programPlanSchedule.getStartDate(),0));
		}
		//일정 : -9시간 처리 끝---------------------------
		// dynamic update start
		ProgramPlanSchedule existing = programPlanScheduleRepository.getOne(programPlanSchedule.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanSchedule, existing);
		// dynamic update end
		programPlanSchedule =  programPlanScheduleRepository.save(existing);
		programPlanScheduleRepository.refresh(programPlanSchedule);
		
		ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
				programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
				programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
				programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
				programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
				programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
				programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
				programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramPlanScheduleDto update(String id, ProgramPlanSchedule programPlanSchedule) {
		UpdateUtil updateUtil = new UpdateUtil();
		//일정 : -9시간 처리 시작---------------------------
		if(programPlanSchedule.getStartDate() != null) {
			programPlanSchedule.setStartDate(DateUtils.convertGMTTime(programPlanSchedule.getStartDate(),0));
		}
		//일정 : -9시간 처리 끝---------------------------
		ProgramPlanSchedule existing = programPlanScheduleRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanSchedule, existing);
		programPlanSchedule =  programPlanScheduleRepository.save(existing);
		programPlanScheduleRepository.refresh(programPlanSchedule);

		ProgramPlanScheduleDto dto = new ProgramPlanScheduleDto(programPlanSchedule.getSeq(),
				programPlanSchedule.getId(), programPlanSchedule.getName(), programPlanSchedule.getNameEn(),
				programPlanSchedule.getStartDate(), programPlanSchedule.getStartTime(),
				programPlanSchedule.getDescription(), programPlanSchedule.getProgramPlanDetail(),
				programPlanSchedule.getNote(), programPlanSchedule.getUseClass(),
				programPlanSchedule.getInserted(), programPlanSchedule.getInsertedId(),
				programPlanSchedule.getInsertedIp(), programPlanSchedule.getUpdated(),
				programPlanSchedule.getUpdatedId(), programPlanSchedule.getUpdatedIp());
		return dto;
	}


	@Override
	public void delete(List<Long> seqList) {
		programPlanScheduleRepository.delete(seqList);
	}

	@Override
	public void deleteByProgramPlanDetailSeq(Long programPlanDetailSeq) {
		programPlanScheduleRepository.deleteByProgramPlanDetailSeq(programPlanDetailSeq);
	}
	
	@Override
	public void deleteByProgramPlanDetailList(List<Long> programPlanDetailList) {
		programPlanScheduleRepository.deleteByProgramPlanDetailList(programPlanDetailList);
	}

	@Override
	public List<Schedule> findByProgram(Program program) {
		//List<ProgramPlanSchedule> scheduleList = programPlanScheduleRepository.findByProgram(program);
		//return scheduleList.stream().map(pps->Schedule.builder().programPlanSchedule(pps).build()).collect(Collectors.toList());
		return null;
	}

	@Override
	public List<ProgramPlanSchedule> findByProgramPlanDetail(Long seq) {
		return programPlanScheduleRepository.findByProgramPlanDetail(seq);
	}
	
	
	
	
}
