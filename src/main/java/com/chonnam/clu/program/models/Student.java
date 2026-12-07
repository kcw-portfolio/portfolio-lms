package com.chonnam.clu.program.models;


import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.StudentDto;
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
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * 학생 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student")
public class Student  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 학부/학과 이름(오름차순), 학생이름(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "department.university.name:asc,department.course.seq:asc,department.name:asc,name:asc";

	@Transient
	public static String DEFAULT_FILTER = "seq,id,name,nameEn,registrationNo,studentNo,phone,email,military,militaryName,zipCode,address,addressDetail,"
			+ "grade,gender,genderName,level[id,name],department[seq,name,kind,kindName,university[seq,name],course[seq,name]],majorName,"
			+ "certificationStatus,certificationStatusName,certificationLastUpdated,"
			+ "certificationStaff[seq,name],employment[seq,name],employmentName,agreement,comment,studentHopeProgramList,annual[seq,name],useClass,note,inserted,updated";
	
	/** 학생 시퀀스. */
	@Id
	@SequenceGenerator(name = "student_seq", sequenceName = "student_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "student_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id", unique=true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;
	
	@Column(name = "password", nullable = false)
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;

	/** 주민등록번호. */
	@Column(name = "registration_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String registrationNo;

	
	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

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

	
	/** 병역코드. */
	@Column(name = "military")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer military;
	
	/** 병역정보이름. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0004' and cc.id=military::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String militaryName;

	/** 우편번호. */
	@Column(name = "zip_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String zipCode;
	
	/** 기본주소. */
	@Column(name = "address")
	@JsonView(value = ViewModel.DefaultView.class)
	private String address;	

	/** 상세주소. */
	@Column(name = "address_detail")
	@JsonView(value = ViewModel.DefaultView.class)
	private String addressDetail;
	
	/** 학년. */
	@Column(name = "grade")
	@JsonView(value = ViewModel.DefaultView.class)
	private String grade;
	
	/** 성별코드. */
	@Column(name = "gender")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer gender;
	
	/** 성별정보이름. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0005' and cc.id=gender::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String genderName;
	
	/** 사용자 등급. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "userlevel_id", nullable = true)
	})		
    @JsonView(value = ViewModel.DefaultView.class)
	private AuthLevel level;

	/** 지원과정. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "course_seq", nullable = true)
   	})    
    @JsonView(value = ViewModel.DefaultView.class)
    private Course course;
    
    @Column(name = "course_seq_list")
    @JsonView(value = ViewModel.DefaultView.class)
    private String courseSeq;
    
    @Column(name = "course_code")
    @JsonView(value = ViewModel.DefaultView.class)
    private String courseCode;

    @Column(name = "course_name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String courseName;
    
    /** 대학Seq - 엑셀 업로드 확인용 명칭. */
    @Column(name = "university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long universitySeq;
    
    /** 대학코드 - 엑셀 업로드 확인용 코드. */
    @Column(name = "university_code")
	@JsonView(value = ViewModel.DefaultView.class)
    private String universityCode;
    
    /** 대학명칭 - 엑셀 업로드 확인용 명칭. */
    @Column(name = "university_name")
	@JsonView(value = ViewModel.DefaultView.class)
    private String universityName;
        
    /** 학부/학과. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "department_seq", nullable = true)
   	})    
    private Department department;
    
    /** 학부/학과 명칭. */
    @Column(name = "department_name")
	@JsonView(value = ViewModel.DefaultView.class)
    private String departmentName;
    
    /** 전공명칭. */
    @Column(name = "major_name")
	@JsonView(value = ViewModel.DefaultView.class)
    private String majorName;

    /** 취업처. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "employment_seq", nullable = true)
	})    
    private CommonCode employment;  
    
    /** 취업처 명칭. */
    @Column(name = "employment_name" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
    private String employmentName;
    
	/** 증명사진. */
	@Column(name = "image_headshot", columnDefinition="TEXT")	
	@JsonView(value = ViewModel.DefaultView.class)
	private String imageHeadShot;

	/** 사인 이미지. */
	@Column(name = "image_sign" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String imageSign;
	    
	/** 개인정보 이용 동의 여부. */
	@Column(name = "agreement")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer agreement;
	
	/** 개인정보 이용 동의 일시. */
	@Column(name = "agreement_date")
	@JsonView(value = ViewModel.DefaultView.class)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)	   
	private Date agreementDate;
	
	/** 기타의견 . */
	@Column(name = "comment" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String comment;
	
	/** 비밀번호 상태(0:정상, 1: 비밀번호 최초 셋팅 필요, 2 : 비밀번호 변경 요청중). */
	@Column(name = "password_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer passwordStatus;
	
	/** 비밀번호 상태(0:정상, 1: 비밀번호 최초 셋팅 필요, 2 : 비밀번호 변경 요청중). */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0006' and cc.id=password_status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String passwordStatusName;
	    
	/** 비밀번호 마지막 업데이트 일시. */
	@Column(name = "password_last_updated")
	@JsonView(value = ViewModel.DefaultView.class)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)	   
	private Date passwordLastUpdated;

	/** 인증 여부 및 종류 코드(0:미인증, 1: 메일인증, 2 : 문자인증, 3 : 관리자 인증) . */
	@Column(name = "certification_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer certificationStatus;
	
	/** 인증 여부 및 종류 명칭(0:미인증, 1: 메일인증, 2 : 문자인증, 3 : 관리자 인증). */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0007' and cc.id=certification_status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String certificationStatusName;

	/** 인증일시 . */
	@Column(name = "certification_last_updated")
	@JsonView(value = ViewModel.DefaultView.class)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)	   
	private Date certificationLastUpdated;

	/** 인증처리자 정보. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "certification_staff_seq", nullable = true)
	})    
    private Staff certificationStaff;
    
    /** 학생 참여 희망 프로그램 목록. */
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "student")
    @OrderBy("seq ASC")
    //@JsonIgnore
    private List<StudentHopeProgram> studentHopePrograms = new ArrayList<StudentHopeProgram>();	

    @Transient
    private List<CommonCode> studentHopeProgramCodes = new ArrayList<CommonCode>();

    /** 프로그램 학생 신청 목록. */
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "student")
    @OrderBy("seq ASC")
    @JsonIgnore
    private List<ProgramApply> programApplies = new ArrayList<ProgramApply>();	
    
    @Transient
    @JsonView(value = ViewModel.DefaultView.class)
	private String studentHopeProgramList;
    
	/** 차년도 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "annual_seq", nullable = true)
   	})    
    private Annual annual;


    public void changeAgreementStatus(){
    	this.agreement = 1;
    	this.agreementDate = new Date();
	}
    
    public StudentDto toDto() {
 	   
 		StudentDto dto =  StudentDto.builder()
 		 	.seq(this.seq)
 		 	.registrationNo(this.registrationNo)
	 		.name(this.name)
	 		.studentNo(this.studentNo)
	 		.phone(this.phone)
	 		.email(this.email)
	 		.grade(this.grade)
	 		.gender(this.gender)
	 		.genderName(this.genderName)
	 		.universitySeq(this.universitySeq)
	 		.courseSeq(this.courseSeq)
	 		.courseName(this.courseName)
	 		.majorName(this.majorName)
	 		.agreement(this.agreement)
	 		.comment(this.comment)
	 		.department(this.department)
	 		.id(this.id).
	 		 build();
 		
 		if(this.department!=null) {
 			dto.setDepartmentName(this.getDepartment().getName());
 			
 			if(this.department.getUniversity()!=null) {
 				dto.setUniversityName(this.getDepartment().getUniversity().getName());
 			}
 			
 		}
 		
 		return dto;
    }
    
    public ProgramChangeVO.StudentVO toView() {
    	return ProgramChangeVO.StudentVO.builder().department(this.department)
				.email(this.email).grade(this.grade).genderName(this.genderName)
				.name(this.name).phone(this.phone).registrationNo(this.registrationNo)
				.seq(this.seq).id(this.id).studnetNo(this.studentNo).universityName(this.getDepartment().getUniversity().getName())
				.departmentName(this.getDepartment().getName())
				.build();
    	
    }
    
    
    
    public Student(Long seq) {
    	this.seq = seq;
    }
    


}
