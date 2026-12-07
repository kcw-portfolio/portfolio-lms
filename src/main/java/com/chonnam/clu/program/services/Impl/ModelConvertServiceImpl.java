package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.isNull;

import java.util.List;
import java.util.stream.Collectors;

import javax.print.attribute.standard.Destination;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.stereotype.Component;

import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.program.converter.ProgramChangeConverter;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.services.ModelConvertService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

@Component
public class ModelConvertServiceImpl implements ModelConvertService{

	public ModelConvertServiceImpl(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}
	
	private ModelMapper modelMapper;
	

	@Override
	public Program historyToCurrentProgram(ProgramChangeVO.History source, Program destination) throws JsonMappingException, JsonProcessingException {
	
		if(isNull(modelMapper.getTypeMap(Program.class,Program.class))) {
			modelMapper.addMappings(new ProgramChangeConverter()); //변환 옵션
		}
		
		modelMapper.getConfiguration().setSkipNullEnabled(true); // Null 스킵 
		Program sourceProgram = source.getProgram();
		modelMapper.map(sourceProgram, destination);
		return destination;		
	}


	@Override
	public List<ProgramChangeFile> toProgramChangeFile(List<ProgramPlanFile> files) {
		
		List<ProgramChangeFile> changeFiles = files.stream().filter(f->f!=null)
						.map(file->modelMapper.map(file,ProgramChangeFile.class))
						.collect(Collectors.toList());
		
		return changeFiles;
		
	
	}
	
	@Override
	public List<ProgramPlanFile> toProgramPlanFile(List<ProgramChangeFile> files) {
			
			TypeMap<ProgramChangeFile,ProgramPlanFile> typeMap = modelMapper.getTypeMap(ProgramChangeFile.class,ProgramPlanFile.class);
			if(typeMap == null) {
				modelMapper.typeMap(ProgramChangeFile.class, ProgramPlanFile.class).addMappings(mapper->{
						mapper.skip(ProgramPlanFile::setSeq); // 객체 변환 seq 무시
				});
			}			
			return files.stream().map(file->modelMapper.map(file,ProgramPlanFile.class)).collect(Collectors.toList());

	}


	@Override
	public <T,R> List<R> convertToOrigin(Class<T> sourceType,Class<R> destType, List<T> instances) {
		
		String className = sourceType.getSimpleName(); 
		
		switch(className) {
			case "Student":
//				return convertStudentToProgramApply(instances,destType);
				break;
			default:
				break;
		}
		return null;
	}
}
