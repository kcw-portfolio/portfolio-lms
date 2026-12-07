package com.chonnam.clu.excel.upload.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 프로그램 신-구 코드 매핑 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "programmappinguploadlog")
public class ProgramMappingUploadLog extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** 프로그램 신-구 코드 매핑 시퀀스. */
	@Id
	@SequenceGenerator(name = "programmappinguploadlog_seq", sequenceName = "programmappinguploadlog_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programmappinguploadlog_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
   
	/** ProgramMappingUpload Seq. */
	@Column(name = "program_mapping_upload_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long programMappingUploadSeq; 
	
	/** Old 대학교 seq. */
	@Column(name = "old_university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long oldUniversitySeq;

	/** Old 대학교 코드. */
	@Column(name = "old_university_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldUniversityCode;
	

	/** Old 대학교 명칭. */
	@Column(name = "old_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldUniversityName;
	
	/** Old 트랙 seq. */
	@Column(name = "old_course_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldCourseSeq;
	
	/** Old 트랙 코드. */
	@Column(name = "old_course_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldCourseCode;
	
	/** Old 트랙 명칭. */
	@Column(name = "old_course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldCourseName;
	
	/** 구 년월. */
	@Column(name = "old_year_month")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldYearMonth;

	/** 구 코드 순서. */
	@Column(name = "old_num")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldNum;

	
	/** 구 기간 코드. */
	@Column(name = "old_period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldPeriod;

	/** 구-접수번호-기간코드없음 - 값. */
	@Column(name = "old_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCode;
	
	/** 구-접수번호-기간코드포함 - 값. */
	@Column(name = "old_program_code_period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCodePeriod;
		
	
	/** 구 프로그램명. */
	@Column(name = "old_program_name", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramName;
		
	/** 신 프로그램명. */
	@Column(name = "new_program_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newProgramName;
	
	/** new 대학교 seq. */
	@Column(name = "new_university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long newUniversitySeq;

	/** new 대학교 코드. */
	@Column(name = "new_university_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newUniversityCode;
	

	/** new 대학교 명칭. */
	@Column(name = "new_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newUniversityName;
	
	/** new 트랙 seq. */
	@Column(name = "new_course_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newCourseSeq;
	
	/** new 트랙 코드. */
	@Column(name = "new_course_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newCourseCode;
	
	/** new 트랙 명칭. */
	@Column(name = "new_course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newCourseName;
	
					
	/** 신 프로그램상 Seq. */
	@Column(name = "new_top_program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long newTopProgramSeq;
	
	/** 신 프로그램상 코드. */
	@Column(name = "new_top_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newTopProgramCode;
	
	/** 신 프로그램상 명칭. */
	@Column(name = "new_top_program_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newTopProgramName;

	/** 신 프로그램하 Seq. */
	@Column(name = "new_bottom_program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long newBottomProgramSeq;
	
	/** 신 프로그램하 코드. */
	@Column(name = "new_bottom_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newBottomProgramCode;
	
	/** 신 프로그램하 명칭. */
	@Column(name = "new_bottom_program_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newBottomProgramName;

	/** 신 년월. */
	@Column(name = "new_year_month")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newYearMonth;
	
	/** 신 년월일. */
	@Column(name = "new_year_month_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newYearMonthDate;
	
	/** 신 프로그램 Seq. */
	@Column(name = "new_program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long newProgramSeq;
		
	/** 신 접수순서 Seq. */
	@Column(name = "new_num")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long newNum;
	
	/** 신 프로그램 코드. */
	@Column(name = "new_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newProgramCode;
	
	/** 에러코드. */
	@Column(name = "error_code", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer errorCode;
	
	/** 에러내용. */
	@Column(name = "error_message", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String errorMessage;
	
	
}
