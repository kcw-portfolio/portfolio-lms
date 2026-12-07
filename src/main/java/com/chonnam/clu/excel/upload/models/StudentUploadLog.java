package com.chonnam.clu.excel.upload.models;

import java.io.Serializable;
import java.util.Date;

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

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 과거 프로그램 신청 정보 등록을 위한 사용자 등록 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "studentuploadlog")
public class StudentUploadLog extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/**  사용자 등록 시퀀스. */
	@Id
	@SequenceGenerator(name = "studentuploadlog_seq", sequenceName = "studentuploadlog_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "studentuploadlog_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
	
	/** 학생 seq 번호 . */
	@Column(name = "student_upload_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long studentUploadSeq;
	
	/** 엑셀시트 원본 번호 . */
	@Column(name = "original_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private String originalSeq;
		
	/** 대학교 seq. */
	@Column(name = "university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long universitySeq;

	/** 대학교 코드. */
	@Column(name = "university_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityCode;
	

	/** 대학교 명칭. */
	@Column(name = "university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityName;
	
	/** 과정 seq. */
	@Column(name = "course_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long courseSeq;
	
	/** 과정 코드. */
	@Column(name = "course_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseCode;
	
	/** 과정 명칭. */
	@Column(name = "course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseName;
	
	/** 학부/학과 seq. */
	@Column(name = "department_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long departmentSeq;
		
	/** 학부/학과 명칭. */
	@Column(name = "department_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String departmentName;
		
	/** 전공 명칭. */
	@Column(name = "major_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String majorName;
		
	
	/** 아이디. */
	@Column(name = "id", unique=true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;
	
	@Column(name = "password", nullable = true)
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@JsonView(value = ViewModel.DefaultView.class)
	private String password;
	
	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 학년. */
	@Column(name = "grade")
	@JsonView(value = ViewModel.DefaultView.class)
	private String grade;
	
	/** 학번. */
	@Column(name = "student_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String studentNo;

	/** 연락처. */
	@Column(name = "phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String phone;

	/** 이메일. */
	@Column(name = "email")
	@JsonView(value = ViewModel.DefaultView.class)
	private String email;

	/** 주민등록번호. */
	@Column(name = "registration_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String registrationNo;
	
	/** 성별코드. */
	@Column(name = "gender")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer gender;
	
	/** 성별정보이름. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0005' and cc.id=gender::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String genderName;
	
	/** 병역코드. */
	@Column(name = "military")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer military;
	
	/** 병역정보이름. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0004' and cc.id=military::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String militaryName;
	
	
	/** 비밀번호 상태(0:정상, 1: 비밀번호 최초 셋팅 필요, 2 : 비밀번호 변경 요청중). */
	@Column(name = "password_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer passwordStatus;
	    
	/** 비밀번호 마지막 업데이트 일시. */
	@Column(name = "password_last_updated")
	@JsonView(value = ViewModel.DefaultView.class)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)	   
	private Date passwordLastUpdated;

	/** 인증 여부 및 종류(0:미인증, 1: 메일인증, 2 : 문자인증) . */
	@Column(name = "certification_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer certificationStatus;
		
	/** 인증일시 . */
	@Column(name = "certification_last_updated")
	@JsonView(value = ViewModel.DefaultView.class)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)	   
	private Date certificationLastUpdated;
	
	/** 프로그램 이수 합계. */
	@Column(name = "program_count")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programCount;
	
	/** 차년도 정보. */
	@Column(name = "annual_seq")
	@JsonView(value = ViewModel.DefaultView.class)    
	private Long annualSeq;
	
	/** 에러코드. */
	@Column(name = "error_code", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer errorCode;
	
	/** 에러내용. */
	@Column(name = "error_message", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String errorMessage;
	
}
