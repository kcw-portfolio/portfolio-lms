package com.chonnam.clu.excel.upload.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Student;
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
public class ProgramApplyUploadLogDto implements Serializable {
	
	/**
	 * 
	 */
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	private Long seq;  
	private String originalSeq;
	private Long programUploadSeq; 
	private String programName;		
	private String programUniversityName;	
	private String oldProgramCode;	
	private String newProgramCode;
	private Long studentUploadSeq;
	private String studentName;
	private String studentUniversityName;
	private Long studentProgramCount;
	private Integer errorCode;
	private String errorMessage;

}
