package com.chonnam.clu.excel.upload.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 프로그램 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "programuploadlog")
public class ProgramUploadLog extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 등록 로그 시퀀스. */
	@Id
	@SequenceGenerator(name = "programuploadlog_seq", sequenceName = "programuploadlog_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programuploadlog_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** ProgramUpload Seq. */
	@Column(name = "program_upload_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programUploadSeq;
		
	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 구코드 기간 미포함. */
	@Column(name = "old_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCode;  
	
	/** 구코드 기간 포함. */
	@Column(name = "old_program_code_period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCodePeriod;  	
	
	/** 구 프로그램명. */
	@Column(name = "old_program_name", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramName;
	
	/** 신코드. */
	@Column(name = "new_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newProgramCode;  
	
	/** 차년도 Seq. */
	@Column(name = "annual_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long annualSeq;
	
	/** 차년도 이름. */
	@Column(name = "annual_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String annualName;
	
	/** 대학교. */
	@Column(name = "university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long universitySeq;
	
	/** 대학코드. */
	@Column(name = "university_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityCode;    
	
	/** 대학이름. */
	@Column(name = "university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityName;   
	
	/** 트랙. */
	@Column(name = "course_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private String courseSeq;
    
	/** 트랙 코드. */
	@Column(name = "course_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseCode;    
	
	/** 트랙 이름. */
	@Column(name = "course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseName; 
        
	/** 프로그램(상). */
	@Column(name = "topProgram_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long topProgramSeq;
    
	/** 프로그램(상) 코드. */
	@Column(name = "top_program_commoncode_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String topProgramCode; 
	
	/** 프로그램(상) 코드. */
	@Column(name = "top_program_commoncode_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String topProgramName; 
    
	/** 프로그램(하). */
	@Column(name = "bottomProgram_seq")
	@JsonView(value = ViewModel.DefaultView.class)  
    private Long bottomProgramSeq;  
    
	/** 프로그램(하) 코드. */
	@Column(name = "bottom_program_commoncode_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String bottomProgramCode; 	
    
	/** 프로그램(하) 이름. */
	@Column(name = "bottom_program_commoncode_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String bottomProgramName; 
	
    
	/** 신청일자. */
	@Column(name = "apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String applyDate;

    /** 승인/미승인일자. */
	@Column(name = "aprove_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String approveDate;
	
	/** 접수/반려일자. */
	@Column(name = "receipt_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String receiptDate;
	
    /** 접수일자별 순서. */
	@Column(name = "receipt_date_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer receiptDateSeq;
	
	/** 프로그램 번호. */
	@Column(name = "program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programCode;
	
	/** 프로그램상태. */
	@Column(name = "program_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer programStatus;
	
	/** 에러코드. */
	@Column(name = "error_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer errorCode;
	
	/** 에러내용. */
	@Column(name = "error_message", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String errorMessage;

}
