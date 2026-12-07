package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.ProgramApplyHopeProgramDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramApplyHopeProgramRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.program.services.ProgramApplyHopeProgramService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramApplyHopeProgramServiceImpl implements ProgramApplyHopeProgramService {
	
	private final Logger LOG = LogManager.getLogger(ProgramApplyHopeProgramServiceImpl.class);

	@Autowired
	private ProgramApplyHopeProgramRepository programApplyHopeProgramRepository;

	@Autowired
	private CommonCodeRepository commonCodeRepository;

	@Autowired
	private ProgramApplyRepository programApplyRepository;
	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programApplyHopeProgramRepository.findAll(searchParam, parameters);
		return t;
	}	
	

	@Override
	public List<ProgramApplyHopeProgramDto> findAllByProgramApplySeqOri(Long programApplySeq) {
		
		List<ProgramApplyHopeProgramDto> dtoList = new ArrayList<ProgramApplyHopeProgramDto>();		
		List<ProgramApplyHopeProgram> programApplyHopeProgramList = programApplyHopeProgramRepository.findAllByProgramApplySeq(programApplySeq);
		
	
		
		for (ProgramApplyHopeProgram programApplyHopeProgram : programApplyHopeProgramList) {

			
			LOG.info("programApplyHopeProgram Seq : " + programApplyHopeProgram.getProgramApplyHopeProgram().getSeq());
			LOG.info("programApplyHopeProgram Name : " + programApplyHopeProgram.getProgramApplyHopeProgram().getName());
			LOG.info("programApplyHopeProgram ParentCode getSeq : " + programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getSeq());
			LOG.info("programApplyHopeProgram ParentCode getName : " + programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getName());
			LOG.info("programApplyHopeProgram ParentCode.ParentCode Seq : " + programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getParentCode().getSeq());
			LOG.info("programApplyHopeProgram ParentCode.ParentCode Name : " + programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getParentCode().getName());
			/*
			ProgramApplyHopeProgramDto dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
					null, programApplyHopeProgram.getProgramApplyHopeProgram(),
					programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
					programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
					programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
					programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
					programApplyHopeProgram.getUpdatedIp());
			
			dtoList.add(dto);
			*/
		}

		return dtoList;
	}

	
	@Override
	public List<CommonCodeDto> findAllByProgramApplySeq(Long programApplySeq) {
		
		List<CommonCodeDto> dtoList = new ArrayList<CommonCodeDto>();
		List<CommonCode> businessList = null;
		
		//사업이름 목록 반환
		businessList = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCode("1", "p001", null, null);			
		List<ProgramApplyHopeProgram> programApplyHopeProgramList = programApplyHopeProgramRepository.findAllByProgramApplySeq(programApplySeq);		
		for (int i = 0; i < businessList.size(); i++) {
			//미지정 제외
			if("미지정".equals(businessList.get(i).getName())) continue;
			CommonCode commonCode = businessList.get(i);
			List<CommonCode> list = new ArrayList<CommonCode>();
			commonCode.setChilds(null);
			for (ProgramApplyHopeProgram programApplyHopeProgram : programApplyHopeProgramList) {
				if(programApplyHopeProgram.getProgramApplyHopeProgram() != null &&
						programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode() != null &&
								programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getParentCode() != null &&
						commonCode.getSeq() == programApplyHopeProgram.getProgramApplyHopeProgram().getParentCode().getParentCode().getSeq()) {
					CommonCode commonCode2 = programApplyHopeProgram.getProgramApplyHopeProgram();
					commonCode2.setValue(programApplyHopeProgram.getValue());	//DB 값으로 value 변경
					commonCode2.setChilds(null);
					commonCode2.setParentCode(null);
					list.add(commonCode2);
				}
			}			
			commonCode.setChilds(list);			
			CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
			commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
			commonCode.getAlias(), commonCode.getDepth(), 
			commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
			commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
			commonCode.getLen(),
			commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
			commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
			commonCode.getUpdatedId(), commonCode.getUpdatedIp());
	
			dtoList.add(dto);
			
		}
		
		return dtoList;
	}


	@Override
	public ProgramApplyHopeProgramDto getOneBySeq(Long seq) {
		ProgramApplyHopeProgram programApplyHopeProgram =  programApplyHopeProgramRepository.getOne(seq);
		ProgramApplyHopeProgramDto dto = null;
		
		if(programApplyHopeProgram!=null) {			
			
			dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
					programApplyHopeProgram.getProgramApply(), programApplyHopeProgram.getProgramApplyHopeProgram(),
					programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
					programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
					programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
					programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
					programApplyHopeProgram.getUpdatedIp());
		}
		
		return dto;
	}


	@Override
	public ProgramApplyHopeProgramDto insert(ProgramApplyHopeProgram programApplyHopeProgram) {
		programApplyHopeProgram.setUseClass(1);
		programApplyHopeProgram.setInserted(new Date());
		programApplyHopeProgram = programApplyHopeProgramRepository.save(programApplyHopeProgram);
		programApplyHopeProgramRepository.refresh(programApplyHopeProgram);
		
		ProgramApplyHopeProgramDto dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
				programApplyHopeProgram.getProgramApply(), programApplyHopeProgram.getProgramApplyHopeProgram(),
				programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
				programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
				programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
				programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
				programApplyHopeProgram.getUpdatedIp());
		return dto;
	}

	
	@Override
	public List<ProgramApplyHopeProgramDto> insertMultiByProgramApply(Long programApplySeq, List<ProgramApplyHopeProgram> programApplyHopePrograms) {
		
		List<ProgramApplyHopeProgramDto> dtoList = new ArrayList<ProgramApplyHopeProgramDto>();
		
		///////////programApplyHopeProgramRepository.delete(studentSeq);
		programApplyHopeProgramRepository.delete(programApplySeq);
		
		///////////Student student = studentRepository.findBySeq(studentSeq);
		ProgramApply programApply = programApplyRepository.findBySeq(programApplySeq);
		for (ProgramApplyHopeProgram programApplyHopeProgram : programApplyHopePrograms) {
			
			CommonCode hopeProgram2 = programApplyHopeProgram.getProgramApplyHopeProgram();			
			CommonCode hopeProgram = commonCodeRepository.findBySeq(programApplyHopeProgram.getProgramApplyHopeProgram().getSeq());
			
			if(hopeProgram != null) {
				/////////////////programApplyHopeProgram.setStudent(student);
				programApplyHopeProgram.setProgramApply(programApply);
				programApplyHopeProgram.setProgramApplyHopeProgram(hopeProgram);
				programApplyHopeProgram.setValue(programApplyHopeProgram.getValue());
				programApplyHopeProgram.setUseClass(1);
				programApplyHopeProgram.setInserted(new Date());
				programApplyHopeProgram = programApplyHopeProgramRepository.save(programApplyHopeProgram);
				programApplyHopeProgramRepository.refresh(programApplyHopeProgram);
				
				ProgramApplyHopeProgramDto dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
						programApplyHopeProgram.getProgramApply(), programApplyHopeProgram.getProgramApplyHopeProgram(),
						programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
						programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
						programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
						programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
						programApplyHopeProgram.getUpdatedIp());
				dtoList.add(dto);				
			}
		}

		return dtoList;
	}
	

	
	@Override
	public ProgramApplyHopeProgramDto update(ProgramApplyHopeProgram programApplyHopeProgram) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramApplyHopeProgram existing = programApplyHopeProgramRepository.getOne(programApplyHopeProgram.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programApplyHopeProgram, existing);
		// dynamic update end
		programApplyHopeProgram =  programApplyHopeProgramRepository.save(existing);
		programApplyHopeProgramRepository.refresh(programApplyHopeProgram);

		ProgramApplyHopeProgramDto dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
				programApplyHopeProgram.getProgramApply(), programApplyHopeProgram.getProgramApplyHopeProgram(),
				programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
				programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
				programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
				programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
				programApplyHopeProgram.getUpdatedIp());

		return dto;
	}

	@Override
	public ProgramApplyHopeProgramDto update(Long seq, ProgramApplyHopeProgram programApplyHopeProgram) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramApplyHopeProgram existing = programApplyHopeProgramRepository.getOne(seq);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(programApplyHopeProgram, existing);
		// dynamic update end
		programApplyHopeProgram =  programApplyHopeProgramRepository.save(existing);
		programApplyHopeProgramRepository.refresh(programApplyHopeProgram);
		
		ProgramApplyHopeProgramDto dto = new ProgramApplyHopeProgramDto(programApplyHopeProgram.getSeq(),
				programApplyHopeProgram.getProgramApply(), programApplyHopeProgram.getProgramApplyHopeProgram(),
				programApplyHopeProgram.getValue(), programApplyHopeProgram.getNote(),
				programApplyHopeProgram.getUseClass(), programApplyHopeProgram.getInserted(),
				programApplyHopeProgram.getInsertedId(), programApplyHopeProgram.getInsertedIp(),
				programApplyHopeProgram.getUpdated(), programApplyHopeProgram.getUpdatedId(),
				programApplyHopeProgram.getUpdatedIp());

		return dto;
	}
	
	@Override
	public void delete(List<Long> seqList) {
		programApplyHopeProgramRepository.delete(seqList);
	}


	@Override
	public void deleteByProgramApply(List<Long> programApplySeqList) {
		programApplyHopeProgramRepository.deleteByProgramApplyProgramSeq(programApplySeqList);
	}
}
