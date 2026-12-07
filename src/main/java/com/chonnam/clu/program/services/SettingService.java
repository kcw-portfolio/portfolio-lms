package com.chonnam.clu.program.services;

import java.util.List;

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Setting;
import com.chonnam.clu.utils.SearchParam;

public interface SettingService {
	
	public Setting findBySeq(Long seq);
	
}
