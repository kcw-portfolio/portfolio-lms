package com.chonnam.clu.utils;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MetaData {
	public Long total;
	
	public Long page;
	
	public Long size;
	
	public List<?> columns;

}
