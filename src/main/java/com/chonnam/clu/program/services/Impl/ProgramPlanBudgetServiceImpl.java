package com.chonnam.clu.program.services.Impl;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramChangeVO.Budget;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramPlanBudgetDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.repositories.ProgramPlanBudgetRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.ProgramPlanBudgetService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramPlanBudgetServiceImpl implements ProgramPlanBudgetService {
	
	private final Logger LOG = LogManager.getLogger(ProgramPlanBudgetServiceImpl.class);
	

	@Autowired
	private ProgramPlanBudgetRepository programPlanBudgetRepository;
	
	@Autowired
	private ProgramRepository programRepository;

	DecimalFormat format = new DecimalFormat("##,###,##0");
		
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programPlanBudgetRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramPlanBudgetDto getOneById(String id) {
		ProgramPlanBudget programPlanBudget =  programPlanBudgetRepository.findById(id);
		
		ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
				programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
				programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
				programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
				programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
				programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
				programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
		return dto;
	}
	

	@Override
	public ProgramPlanBudgetDto getOneBySeq(Long seq) {
		ProgramPlanBudget programPlanBudget =  programPlanBudgetRepository.getOne(seq);
		ProgramPlanBudgetDto dto = null;
		
		if(programPlanBudget!=null) {
		
			dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
					programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
					programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
					programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
					programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
					programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
					programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public List<ProgramPlanBudgetDto> getListByProgram(Long programSeq) {
		
		List<ProgramPlanBudget> list = programPlanBudgetRepository.findByProgram(programSeq);
		
		List<ProgramPlanBudgetDto> dtoList = new ArrayList<ProgramPlanBudgetDto>();
		
		for (int i = 0; i < list.size(); i++) {
			ProgramPlanBudget programPlanBudget = list.get(i);			
			ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
					programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
					programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
					programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
					programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
					programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
					programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
			dtoList.add(dto);
		}

		return dtoList;
	}
		
	@Override
	public List<ProgramPlanBudgetDto> insertMulti(List<ProgramPlanBudget> programPlanBudgets) {

		List<ProgramPlanBudgetDto> dtoList = new ArrayList<ProgramPlanBudgetDto>();
		
		Long programSeq = programPlanBudgets.get(0).getProgram().getSeq();
		//program seq에 의한 자료 삭제
		programPlanBudgetRepository.deleteByProgram(programSeq);
		
		for (int i = 0; i < programPlanBudgets.size(); i++) {
			ProgramPlanBudget programPlanBudget = programPlanBudgets.get(i);
			if(programPlanBudget.getQuantity() == null) programPlanBudget.setQuantity(0d);
			if(programPlanBudget.getUnitPrice() == null) programPlanBudget.setUnitPrice(0d);
			Double amount =  programPlanBudget.getQuantity() * programPlanBudget.getUnitPrice();
			programPlanBudget.setAmount(amount);
			//programPlanBudget.setOutput(programPlanBudget.getQuantity() + " X " + programPlanBudget.getUnitPrice() + " = " + amount);
			programPlanBudget.setOutput(format.format(programPlanBudget.getQuantity()) + " x " + format.format(programPlanBudget.getUnitPrice()) + " = " + format.format(amount));
			if (programPlanBudget.getProgramPlanBudget() != null
					&& programPlanBudget.getQuantity() != null
					&& programPlanBudget.getUnitPrice() != null) {
				programPlanBudget.setUseClass(1);
				programPlanBudget.setInserted(new Date());
				
				programPlanBudget = programPlanBudgetRepository.save(programPlanBudget);
				LOG.info("programPlanBudget.seq: "+programPlanBudget.getSeq());
				//programPlanBudgetRepository.refresh(programPlanBudget);
				
				ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
						programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
						programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
						programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
						programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
						programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
						programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
				
				dtoList.add(dto);
			}
		}

		return dtoList;
	}
	@Override
	public ProgramPlanBudgetDto insert(ProgramPlanBudget programPlanBudget) {
		programPlanBudget.setUseClass(1);
		programPlanBudget.setInserted(new Date());
		
		if(programPlanBudget.getQuantity() == null) programPlanBudget.setQuantity(0d);
		if(programPlanBudget.getUnitPrice() == null) programPlanBudget.setUnitPrice(0d);
		Double amount =  programPlanBudget.getQuantity() * programPlanBudget.getUnitPrice();
		programPlanBudget.setAmount(amount);
		programPlanBudget.setOutput(format.format(programPlanBudget.getQuantity()) + " x " + format.format(programPlanBudget.getUnitPrice()) + " = " + format.format(amount));
		programPlanBudget = programPlanBudgetRepository.save(programPlanBudget);
		programPlanBudgetRepository.refresh(programPlanBudget);
		
		ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
				programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
				programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
				programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
				programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
				programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
				programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
		return dto;
	}
	
	@Override
	public ProgramPlanBudgetDto update(ProgramPlanBudget programPlanBudget) {
		UpdateUtil updateUtil = new UpdateUtil();
		if(programPlanBudget.getQuantity() == null) programPlanBudget.setQuantity(0d);
		if(programPlanBudget.getUnitPrice() == null) programPlanBudget.setUnitPrice(0d);
		Double amount =  programPlanBudget.getQuantity() * programPlanBudget.getUnitPrice();
		programPlanBudget.setAmount(amount);
		programPlanBudget.setOutput(format.format(programPlanBudget.getQuantity()) + " x " + format.format(programPlanBudget.getUnitPrice()) + " = " + format.format(amount));
		// dynamic update start
		ProgramPlanBudget existing = programPlanBudgetRepository.getOne(programPlanBudget.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanBudget, existing);
		// dynamic update end
		programPlanBudget =  programPlanBudgetRepository.save(existing);
		programPlanBudgetRepository.refresh(programPlanBudget);
		
		ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
				programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
				programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
				programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
				programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
				programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
				programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
		return dto;
	}


	@Override
	public ProgramPlanBudgetDto update(String id, ProgramPlanBudget programPlanBudget) {
		UpdateUtil updateUtil = new UpdateUtil();
		if(programPlanBudget.getQuantity() == null) programPlanBudget.setQuantity(0d);
		if(programPlanBudget.getUnitPrice() == null) programPlanBudget.setUnitPrice(0d);
		Double amount =  programPlanBudget.getQuantity() * programPlanBudget.getUnitPrice();
		programPlanBudget.setAmount(amount);
		programPlanBudget.setOutput(format.format(programPlanBudget.getQuantity()) + " x " + format.format(programPlanBudget.getUnitPrice()) + " = " + format.format(amount));
		ProgramPlanBudget existing = programPlanBudgetRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programPlanBudget, existing);
		programPlanBudget =  programPlanBudgetRepository.save(existing);
		programPlanBudgetRepository.refresh(programPlanBudget);

		ProgramPlanBudgetDto dto = new ProgramPlanBudgetDto(programPlanBudget.getSeq(), programPlanBudget.getId(),
				programPlanBudget.getName(), programPlanBudget.getNameEn(), programPlanBudget.getQuantity(),
				programPlanBudget.getUnitPrice(), programPlanBudget.getTimes(), programPlanBudget.getAmount(),
				programPlanBudget.getOutput(), programPlanBudget.getProgram(), programPlanBudget.getProgramPlanBudget(),
				programPlanBudget.getNote(), programPlanBudget.getUseClass(), programPlanBudget.getInserted(),
				programPlanBudget.getInsertedId(), programPlanBudget.getInsertedIp(), programPlanBudget.getUpdated(),
				programPlanBudget.getUpdatedId(), programPlanBudget.getUpdatedIp());
		return dto;
	}


	@Override
	public void delete(List<Long> seqList) {
		programPlanBudgetRepository.delete(seqList);
	}

	@Override
	public void deleteByProgram(Long programSeq) {
		programPlanBudgetRepository.deleteByProgram(programSeq);
	}

	@Override
	public List<Budget> findByProgram(Program program) {
		
		List<ProgramPlanBudget> budgetList = programPlanBudgetRepository.findByProgram(program.getSeq());
		LOG.info("budgetList.size(): "+budgetList.size());
		return budgetList.stream().map(ppb->ProgramChangeVO.Budget.builder().
													program(ppb.getProgram()).
													programPlanBudget(ppb.getProgramPlanBudget()).
													note(ppb.getNote()).
													quantity(ppb.getQuantity().toString()).
													unitPrice(ppb.getUnitPrice().toString())
													.build())
												.collect(Collectors.toList());
		
	}
	
	
	
	
}
