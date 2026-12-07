package com.chonnam.clu.excel.upload.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramUploadLogDto implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long seq;
	private Long programUploadSeq;
	private String id;
	private String name;
	private String nameEn;	
	private String oldProgramCode;  
	private String newProgramCode;
	private Long annualSeq;	
	private String annualName;
	private Long universitySeq;	
	private String universityCode;    
	private String universityName; 
	private String courseSeq;
	private String courseCode; 
	private String courseName; 
	private Long topProgramSeq;
	private String topProgramCode; 
	private String topProgramName; 
	private Long bottomProgramSeq;
	private String bottomProgramCode; 
	private String bottomProgramName; 
	private String applyDate;
	private String approveDate;
	private String receiptDate;
	private Integer receiptDateSeq;
	private String programCode;
	private Integer programStatus;   
	private Integer errorCode;
	private String errorMessage;
}
