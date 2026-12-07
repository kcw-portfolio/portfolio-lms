package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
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

import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 학생 신청 정보 모델 클래스.
 */
//@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programapply")
public class ProgramApply extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 학부/학과 이름(오름차순), 학생이름(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "student.department.university.name:asc,student.department.course.seq:asc,student.department.name:asc,student.name:asc";

	/** 프로그램 학생 신청 정보 시퀀스. */
	@Id
	@SequenceGenerator(name = "programapply_seq", sequenceName = "programapply_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programapply_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_seq", nullable = true)
	})    
	private Program program;
	
	/** 학생 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "student_seq", nullable = true)
	})    
	private Student student;

	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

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
	
	/** 트랙. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "course_seq", nullable = true)
   	})    
    private Course course;
    
    @Column(name = "course_name")
    @JsonView(value = ViewModel.DefaultView.class)
    private String courseName;
    
    /** 대학명칭 . */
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
	    
	/** 기타의견 . */
	@Column(name = "comment" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String comment;
	
	/** 신청 정보 코드(0:개별신청, 1: 담당자 신청). */
	@Column(name = "apply_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer applyStatus;
	
	/** 신청 정보 이름(0:개별신청, 1: 담당자 신청). */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0008' and cc.id=apply_status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String applyStatusName;
	
	/** 신청 시기  코드(0:온라인신청, 1: 개설신청, 2: 변경신청). */
	@Column(name = "apply_kind")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer applyKind;
	
	/** 신청 시기 이름(0:온라인신청, 1: 개설신청, 2: 변경신청). */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0009' and cc.id=apply_kind::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String applyKindName;
	
	/** 학적상태 코드 (0:신청접수, 1:취소, 2:이수, 3:미이수). */
	@Column(name = "status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer status;
	
	/** 학적상태(0:신청접수, 1:취소, 2:이수, 3:미이수). */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='p007' and cc.id=status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String statusName;
	
	/** 이수 일자. */
	@Column(name = "completion_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date completionDate;
	
	/** 이수처리자 정보. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "completion_staff_seq", nullable = true)
	})    
    private Staff completionStaff;
    
    /** 학생 참여 희망 프로그램 목록. */
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "programApply")
    @OrderBy("seq ASC")
    @JsonIgnore
    private List<ProgramApplyHopeProgram> programApplyHopePrograms = new ArrayList<ProgramApplyHopeProgram>();	

    @Transient
    private List<CommonCode> programApplyHopeProgramCodes = new ArrayList<CommonCode>();

	/** 만족도 정보 **/
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "programApply", cascade = CascadeType.REMOVE)
	@JsonIgnore
	private List<Satisfaction> satisfactions = new ArrayList<>();
	
	@Formula(" (select count(*) > 0 from satisfaction s where s.programapply_seq=seq and s.submit_date is not null ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Boolean satisfactionStatus;

	/** 장학금 신청 상세 **/
	/*
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "programApply")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<AwardApplyDetail> awardApplyDetails = new ArrayList<AwardApplyDetail>();
	*/
	
	/** 활동 수기 **/
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "programApply")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<ProgramReview> programReviews = new ArrayList<ProgramReview>();
	
    @Transient
    @JsonView(value = ViewModel.DefaultView.class)
	private String programApplyHopeProgramList;
    
    @Builder
    public ProgramApply(Program program,Student student,Integer applykind,Integer applyStatus) {
    		this.program = program;
    		this.student = student;
    		this.applyKind = applykind;
    		this.applyStatus = applyStatus;
    	
    }
    
    public ProgramApplyDto toDto(){

    	return new ProgramApplyDto(this.getSeq(), this.getProgram(),
				this.getStudent(), this.getId(), this.getRegistrationNo(),
				this.getName(), this.getNameEn(), this.getStudentNo(),
				this.getPhone(), this.getEmail(), this.getMilitary(),
				this.getMilitaryName(), this.getZipCode(), this.getAddress(),
				this.getAddressDetail(), this.getGrade(), this.getGender(),
				this.getGenderName(), this.getCourse(), this.getCourseName(),
				this.getUniversityName(), this.getDepartment(),
				this.getDepartmentName(), this.getMajorName(), this.getEmployment(),
				this.getEmploymentName(), this.getImageHeadShot(), this.getImageSign(),
				this.getComment(), this.getApplyStatus(), this.getApplyStatusName(),
				this.getApplyKind(), this.getApplyKindName(), this.getStatus(),
				this.getStatusName(), this.getCompletionDate(),
				this.getCompletionStaff(),  this.getProgramApplyHopeProgramList(),
				this.getSatisfactionStatus(),this.getNote(), this.getUseClass(),
				this.getInserted(), this.getInsertedId(), this.getInsertedIp(),
				this.getUpdated(), this.getUpdatedId(), this.getUpdatedIp());
	}

	public void changeRecord(Student student){

		this.setUseClass(1);
		this.setInserted(new Date());
		this.setId(student.getId());
		this.setRegistrationNo(student.getRegistrationNo());
		this.setName(student.getName());
		this.setNameEn(student.getNameEn());
		this.setStudentNo(student.getStudentNo());
		this.setPhone(student.getPhone());
		this.setEmail(student.getEmail());
		this.setMilitary(student.getMilitary());
		this.setMilitaryName(student.getMilitaryName());
		this.setAddress(student.getAddress());
		this.setAddressDetail(student.getAddressDetail());
		this.setGrade(student.getGrade());
		this.setGender(student.getGender());
		this.setGenderName(student.getGenderName());
		this.setCourse(student.getCourse());
		this.setCourseName(student.getCourseName());
		this.setUniversityName(student.getUniversityName());
		this.setDepartment(student.getDepartment());
		this.setDepartmentName(student.getDepartmentName());
		this.setMajorName(student.getMajorName());
		this.setEmployment(student.getEmployment());
		this.setEmploymentName(student.getEmploymentName());
		this.setImageHeadShot(student.getImageHeadShot());
		this.setImageSign(student.getImageSign());
		this.setComment(student.getComment());
		this.setApplyStatus(1);		//신청 정보 코드(0:개별신청, 1: 담당자 신청)
		this.setApplyKind(1);		//개설/변경신청 구분 코드(0:온라인신청, 1: 개설신청, 2: 변경신청).
		this.setStatus(0);			//학적상태 코드 (0:신청접수, 1:이수, 2:미이수).

	}

}

