package com.chonnam.clu.program.services;

import java.util.List;

import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

public interface ModelConvertService {
	public Program historyToCurrentProgram(ProgramChangeVO.History source,Program destination)  throws JsonMappingException, JsonProcessingException;
	public List<ProgramChangeFile> toProgramChangeFile(List<ProgramPlanFile> files);
	public List<ProgramPlanFile> toProgramPlanFile(List<ProgramChangeFile> files);
	
	public <T,R> List<R> convertToOrigin(Class<T> sourceType,Class<R> destType, List<T> instances);




}
