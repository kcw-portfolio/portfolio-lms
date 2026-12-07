package com.chonnam.clu.utils;

import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SearchParam {
	
	 private String page;
	    private String limit;
	    private String keyword;

	    private String[] target;

	    private Map<String, String> sort; // key : Sort Column, value : Sort Direction(asc/desc)
	    //private String[] sort;
		private String[] path;			//1:1 mulit search
		
		private String filter;			//요청 지정 항목만 반환
		
		//private Bill bill;
}
