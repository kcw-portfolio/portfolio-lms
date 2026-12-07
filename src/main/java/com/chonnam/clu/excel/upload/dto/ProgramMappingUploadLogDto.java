package com.chonnam.clu.excel.upload.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramMappingUploadLogDto implements Serializable {
	
	/** 프로그램 신-구 코드 매핑 시퀀스. */
	private Long seq;
	private Long programMappingUploadSeq; 
	private Long oldUniversitySeq;
	private String oldUniversityCode;
	private String oldUniversityName;
	private String oldCourseSeq;
	private String oldCourseCode;
	private String oldCourseName;
	private String oldYearMonth;
	private String oldNum;
	private String oldPeriod;
	private String oldProgramCode;
	private String oldProgramCodePeriod;
	private String oldProgramName;
	private String newProgramName;
	private Long newUniversitySeq;
	private String newUniversityCode;
	private String newUniversityName;
	private String newCourseSeq;
	private String newCourseCode;
	private String newCourseName;
	private Long newTopProgramSeq;
	private String newTopProgramCode;
	private String newTopProgramName;
	private Long newBottomProgramSeq;
	private String newBottomProgramCode;
	private String newBottomProgramName;
	private String newYearMonth;
	private String newYearMonthDate;
	private Long newProgramSeq;
	private Long newNum;
	private String newProgramCode;
	private Integer errorCode;
	private String errorMessage;
	
}
