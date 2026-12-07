package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Setting;
import com.chonnam.clu.program.repositories.SettingRepository;
import com.chonnam.clu.program.services.CourseService;
import com.chonnam.clu.program.services.SettingService;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class SettingServiceImpl implements SettingService {
	
	private final Logger LOG = LogManager.getLogger(SettingServiceImpl.class);

	@Autowired
	private SettingRepository settingRepository;

	@Override
	public Setting findBySeq(Long seq) {
		Setting setting =  settingRepository.findBySeq(seq);
				
		return setting;
	}


}
