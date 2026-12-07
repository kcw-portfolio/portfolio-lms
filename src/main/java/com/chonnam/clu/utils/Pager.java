package com.chonnam.clu.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Pager {
	
	private String name;
	private String type;
	private boolean searchable;
	private boolean orderable;

}
