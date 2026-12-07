package com.chonnam.clu.program.dto;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.dto.ProgramChangeVO.History;
import com.chonnam.clu.program.models.Program;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class ProgramChangeDto {
	
	private static Logger LOG = LogManager.getLogger(ProgramChangeDto.class);
	private Long seq;
	private Integer degree;
	private String history;
	private Program program;
	private String reason;
	

	@Builder
	public ProgramChangeDto(Long seq,Integer degree,String history,Program program,String reason) {
		
		this.seq = seq;
		this.degree = degree;
		this.history = history;
		this.program = program;
		this.reason = reason;
		
	}

	@NoArgsConstructor(access = AccessLevel.PROTECTED)
	@Getter
	public static class SubList{

		private Long seq;
		private Integer degree;
		private String changeHistory;
		private String reason;
		private String updated;
		

		@Builder
		public SubList(Integer degree,String changeHistory,String reason,String updated,Long seq){
			this.degree = degree;
			this.changeHistory = changeHistory;
			this.reason = reason;
			this.updated = updated;
			this.seq = seq;
		}

	}
	
	public ProgramChangeVO toView() throws JsonMappingException, JsonProcessingException {
		
		ObjectMapper mapper = new ObjectMapper();
		History history = mapper.readValue(this.getHistory(),ProgramChangeVO.History.class);
		return ProgramChangeVO.builder().reason(this.getReason()).history(history).seq(this.seq).degree(this.degree).build();
	
	}
	
	public ProgramChangeVO toViewWithOutStudentDetail() throws JsonMappingException,JsonProcessingException{
		
		ObjectMapper mapper = new ObjectMapper();
		History history = mapper.readValue(this.getHistory(),ProgramChangeVO.History.class);
		return ProgramChangeVO.builder().reason(this.getReason()).history(history).seq(this.seq).build();
		
		
	}
	
	
	
	
	
	
}
