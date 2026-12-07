package com.chonnam.clu.program.services.Impl;

import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.services.ProgramChangeFileService;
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

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChangeRejectService implements HistoryStatusService{

	private final ProgramRepository programRepository;
	private final ProgramChangeService programChangeService;
	private final ModelConvertService convertService;
	private final CombineService combineService;
	private final ProgramChangeFileService programChangeFileService;


	@Override
	public boolean change(Long programSeq) {
		
		boolean result = false;
		Program program = programRepository.findById(programSeq).orElseThrow(NotFoundElementException::new);
		ProgramChange programChange = programChangeService.findTop1ByProgramByOrderBySeqDesc(program);
		// 변경 요청 상태인 객체만 허용
		isStatus(program);

		try {
			program.changeStatusToNull();
			List<ProgramChangeFile> programChangeFileList = programChangeFileService.findByProgramChange(programChange);
			List<Long> programChangeFileKeyList = programChangeFileList.stream().map(ProgramChangeFile::getSeq).collect(Collectors.toList());
			programChangeFileService.delete(programChangeFileKeyList);
			programChangeService.delete(programChange);
			result = true;
		}catch(RuntimeException e) {
			e.printStackTrace();
		}
		return result;
	}

	private void isStatus(Program program) {
		if (!program.getChangeStatus().equals(ChangeStatus.CHANGE_REQUEST.getStatus())) {
			throw new ChangeStatusException();
		}
	}

}
