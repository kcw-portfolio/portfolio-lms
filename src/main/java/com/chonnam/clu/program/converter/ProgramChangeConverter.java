package com.chonnam.clu.program.converter;

import org.modelmapper.Condition;
import org.modelmapper.PropertyMap;
import org.modelmapper.spi.MappingContext;

import com.chonnam.clu.program.models.Program;

public class ProgramChangeConverter extends PropertyMap<Program,Program>{

	@Override
	protected void configure() {
		
		
		Condition<?, ?> notNull = p ->p.getSource()!=null;
		
		skip(destination.getCooperation());
		skip(destination.getCooperationName());
		skip(destination.getCourse());
		skip(destination.getCourseName());
		skip(destination.getCourse().getName());
		skip(destination.getCourse().getNameEn());
		skip(destination.getNote());
		skip(destination.getBody());
		skip(destination.getOldProgramCode());
		skip(destination.getProgramCode());
		skip(destination.getOldProgramCodePeriod());
		
		when(notNull).map(source.getBudgetPlanDetail().getSeq(),destination.getBudgetPlanDetail().getSeq());
	}

}
