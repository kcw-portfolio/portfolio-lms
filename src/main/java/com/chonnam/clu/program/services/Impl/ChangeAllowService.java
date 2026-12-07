package com.chonnam.clu.program.services.Impl;

import java.util.Queue;

import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.ProgramChangeVO;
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
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChangeAllowService implements HistoryStatusService{

	private final ProgramRepository programRepository;
	private final ProgramChangeService programChangeService;
	private final ModelConvertService convertService;
	private final CombineService combineService;
	
	 /*
	  * 	총괄 관리자 승인
	  */
	@Override
	public boolean change(Long programSeq) {
		

		Program program = programRepository.findById(programSeq).orElseThrow( NotFoundElementException::new );
		ProgramChange programChange = programChangeService.findTop1ByProgramByOrderBySeqDesc(program);
		
		// 변경 요청 상태인 객체만 허용
		if (program.getChangeStatus() != ChangeStatus.CHANGE_ACCEPT.getStatus()) {
			throw new ChangeStatusException();
		}		
		try {
			// history 에서 기존 프로그램으로 이관
			ProgramChangeVO vo = programChange.toDto().toView();
			ProgramChangeVO.History history = vo.getHistory();

			convertService.historyToCurrentProgram(history, program);  //이력 프로그램 정보  -> 현재 프로그램 정보
			combineService.update(history, program, programChange);  // 프로그램 내용 업데이트
			return combineService.updateFiles(program,programChange);  //프로그램 파일  업데이트
			
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	

}
