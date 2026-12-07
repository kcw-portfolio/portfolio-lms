package com.chonnam.clu.program.services.Impl;

import org.springframework.stereotype.Service;

import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.CombineService;
import com.chonnam.clu.program.services.HistoryStatusService;
import com.chonnam.clu.program.services.ModelConvertService;
import com.chonnam.clu.program.services.ProgramChangeService;
import com.chonnam.clu.utils.exception.ChangeStatusException;
import com.chonnam.clu.utils.exception.NotFoundElementException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChangeAcceptService implements HistoryStatusService{

	/*
	 *  관리자 변경 승인 
	 */
	private final ProgramRepository programRepository;
	private final ProgramChangeService programChangeService;
	private final ModelConvertService convertService;
	private final CombineService combineService;
	
	@Override
	public boolean change(Long programSeq) {
		
		boolean result = false;
		Program program = programRepository.findById(programSeq).orElseThrow(() -> new NotFoundElementException());
		
		// 변경 요청 상태인 객체만 허용
		if (program.getChangeStatus() != ChangeStatus.CHANGE_REQUEST.getStatus()) {
			throw new ChangeStatusException();
		}
		
		program.toChangeAccept();
		programRepository.save(program);
		
		ProgramChange programChange  = programChangeService.findTop1ByProgramByOrderBySeqDesc(program);
		programChange.toChangeAccept();
		programChangeService.insert(programChange);
		result = true;
		
		return true;
		
		
	}
	
}
