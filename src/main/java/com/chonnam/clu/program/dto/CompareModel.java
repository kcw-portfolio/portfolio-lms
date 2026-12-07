package com.chonnam.clu.program.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CompareModel {
	private ProgramChangeVO origin;
	private ProgramChangeVO target;
	
	
	@Builder
	public CompareModel(ProgramChangeVO origin,ProgramChangeVO target) {
		this.origin = origin;
		this.target = target;
	}
	
}
