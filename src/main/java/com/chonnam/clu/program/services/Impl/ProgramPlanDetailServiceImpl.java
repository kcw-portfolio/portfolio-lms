package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.ProgramPlanDetailRepository;
import com.chonnam.clu.program.services.ProgramPlanDetailService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramPlanDetailServiceImpl implements ProgramPlanDetailService {
	
	private final Logger LOG = LogManager.getLogger(ProgramPlanDetailServiceImpl.class);

	@Autowired
	private ProgramPlanDetailRepository programPlanDetailRepository;

	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programPlanDetailRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramPlanDetailDto getOneById(String id) {
		ProgramPlanDetail programPlanDetail =  programPlanDetailRepository.findById(id);
		
		ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
				programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
				programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
				programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
				programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
				programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
				programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
				programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
				programPlanDetail.getUpdatedIp());
		return dto;
	}
	

	@Override
	public ProgramPlanDetailDto getOneBySeq(Long seq) {
		ProgramPlanDetail programPlanDetail =  programPlanDetailRepository.getOne(seq);
		ProgramPlanDetailDto dto = null;
		
		if(programPlanDetail!=null) {
		
			dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
					programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
					programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
					programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
					programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
					programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
					programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
					programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
					programPlanDetail.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public List<ProgramPlanDetailDto> getListByProgram(Long programSeq) {
		
		List<ProgramPlanDetail> list = programPlanDetailRepository.findByProgram(programSeq);
		
		List<ProgramPlanDetailDto> dtoList = new ArrayList<ProgramPlanDetailDto>();
		
		for (int i = 0; i < list.size(); i++) {
			ProgramPlanDetail programPlanDetail = list.get(i);	
			ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
					programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
					programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
					programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
					programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
					programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
					programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
					programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
					programPlanDetail.getUpdatedIp());
			dtoList.add(dto);
		}

		return dtoList;
	}
		
	@Override
	public List<ProgramPlanDetailDto> insertMulti(List<ProgramPlanDetail> programPlanDetails) {

		List<ProgramPlanDetailDto> dtoList = new ArrayList<ProgramPlanDetailDto>();

		Long programSeq = programPlanDetails.get(0).getProgram().getSeq();
		//program seq에 의한 자료 삭제
		programPlanDetailRepository.deleteByProgram(programSeq);
		
		for (int i = 0; i < programPlanDetails.size(); i++) {
			ProgramPlanDetail programPlanDetail = programPlanDetails.get(i);	
			if (programPlanDetail.getPeriod() != null
					&& programPlanDetail.getDetailPlace() != null
					&& programPlanDetail.getParticipatiants() != null
					&& programPlanDetail.getAgenda() != null
					&& programPlanDetail.getFuturePlan() != null) {
				programPlanDetail.setUseClass(1);
				programPlanDetail.setInserted(new Date());
				
				programPlanDetail = programPlanDetailRepository.save(programPlanDetail);
				programPlanDetailRepository.refresh(programPlanDetail);
				
				ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
						programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
						programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
						programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
						programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
						programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
						programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
						programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
						programPlanDetail.getUpdatedIp());
				
				dtoList.add(dto);
			}
		}

		return dtoList;
	}
	
	@Override
	public ProgramPlanDetailDto insert(ProgramPlanDetail programPlanDetail) {
		programPlanDetail.setUseClass(1);
		programPlanDetail.setInserted(new Date());
		programPlanDetail = programPlanDetailRepository.save(programPlanDetail);
		programPlanDetailRepository.refresh(programPlanDetail);
		
		ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
				programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
				programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
				programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
				programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
				programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
				programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
				programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
				programPlanDetail.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramPlanDetailDto update(ProgramPlanDetail programPlanDetail) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramPlanDetail existing = programPlanDetailRepository.getOne(programPlanDetail.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanDetail, existing);
		// dynamic update end
		programPlanDetail =  programPlanDetailRepository.save(existing);
		programPlanDetailRepository.refresh(programPlanDetail);
		
		ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
				programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
				programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
				programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
				programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
				programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
				programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
				programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
				programPlanDetail.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramPlanDetailDto update(String id, ProgramPlanDetail programPlanDetail) {
		UpdateUtil updateUtil = new UpdateUtil();
		ProgramPlanDetail existing = programPlanDetailRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanDetail, existing);
		programPlanDetail =  programPlanDetailRepository.save(existing);
		programPlanDetailRepository.refresh(programPlanDetail);

		ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
				programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
				programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
				programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
				programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
				programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
				programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
				programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
				programPlanDetail.getUpdatedIp());
		return dto;
	}


	
	@Override
	public ProgramPlanDetailDto updateWithoutRefresh(ProgramPlanDetail programPlanDetail) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramPlanDetail existing = programPlanDetailRepository.getOne(programPlanDetail.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanDetail, existing);
		// dynamic update end
		programPlanDetail =  programPlanDetailRepository.save(existing);
		
		ProgramPlanDetailDto dto = new ProgramPlanDetailDto(programPlanDetail.getSeq(),
				programPlanDetail.getId(), programPlanDetail.getName(), programPlanDetail.getNameEn(),
				programPlanDetail.getPeriod(), programPlanDetail.getDetailPlace(),
				programPlanDetail.getParticipatiants(), programPlanDetail.getAgenda(),
				programPlanDetail.getFuturePlan(), programPlanDetail.getProgram(), programPlanDetail.getNote(),
				programPlanDetail.getUseClass(), programPlanDetail.getInserted(),
				programPlanDetail.getInsertedId(), programPlanDetail.getInsertedIp(),
				programPlanDetail.getUpdated(), programPlanDetail.getUpdatedId(),
				programPlanDetail.getUpdatedIp());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		programPlanDetailRepository.delete(seqList);
	}

	@Override
	public void deleteByProgram(Long programSeq) {
		programPlanDetailRepository.deleteByProgram(programSeq);
	}

	
	
}
