package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramApplyTotalDto implements Serializable {
	
	/**
	 * 
	 */
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	private Integer total;
	private List<ProgramApplyDto> programApplyDtoList;  
	
}
