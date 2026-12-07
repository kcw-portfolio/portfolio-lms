package com.chonnam.clu.excel.upload.models;

import java.io.Serializable;
import java.util.ArrayList;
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
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Student;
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
@Table(name = "programapplyuploadlog")
public class ProgramApplyUploadLog extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 학생 신청 정보 업로드 로그 시퀀스. */
	@Id
	@SequenceGenerator(name = "programapplyuploadlog_seq", sequenceName = "programapplyuploadlog_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programapplyuploadlog_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
	
	/** 엑셀시트 원본 번호 . */
	@Column(name = "original_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private String originalSeq;
		

	/** 프로그램 정보. */
	@Column(name = "program_upload_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programUploadSeq;	
	
	/** 프로그램 이름. */
	@Column(name = "program_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programName;	
	
	/** 프로그램 대학교 이름. */
	@Column(name = "program_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programUniversityName;
	
	/** 구 프로그램 코드. */
	@Column(name = "old_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCode;	
	
	/** 신 프로그램 코드. */
	@Column(name = "new_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String newProgramCode;
	
	/** 학생 정보. */
	@Column(name = "student_upload_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long studentUploadSeq;
	
	/** 학생 이름. */
	@Column(name = "student_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String studentName;	
	
	/** 학생 대학교 이름. */
	@Column(name = "student_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String studentUniversityName;
	
	/** 프로그램 합계수. */
	@Column(name = "student_program_count")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long studentProgramCount;
	
	/** 에러코드. */
	@Column(name = "error_code", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer errorCode;
	
	/** 에러내용. */
	@Column(name = "error_message", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String errorMessage;

}
