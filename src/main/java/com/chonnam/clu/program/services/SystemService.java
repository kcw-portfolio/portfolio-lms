package com.chonnam.clu.program.services;

import java.util.List;

import com.chonnam.clu.program.dto.SystemDto;
import com.chonnam.clu.program.models.System;

public interface SystemService {
	
	public SystemDto getOneBySeq(Long seq);
	public SystemDto insert(System system);
	public SystemDto update(System system);
	public void delete(List<Long> seqList);

}
