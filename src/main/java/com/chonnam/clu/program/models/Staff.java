package com.chonnam.clu.program.models;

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
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Formula;


/**
 * 관리자 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "staff")
public class Staff  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 학부/학과 이름(오름차순), 학생이름(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "university.name:asc,course.seq:asc,department.seq:asc,name:asc";
	
	@Transient
	public static String DEFAULT_FILTER = "seq,id,name,nameEn,phone,email,level[id,name],department[seq,name,kind,kindName],university[seq,name],course[seq,name],positionCode,positionName,insertedPosition,imageSign,useClass,note,inserted,updated";
	
	
	/** 관리자시퀀스. */
	@Id
	@SequenceGenerator(name = "staff_seq", sequenceName = "staff_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "staff_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id", unique=true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;
	
	@Column(name = "password", nullable = false)
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;

	/** 한글이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 사번. */
	@Column(name = "employee_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String employeeNo;

	/** 연락처. */
	@Column(name = "phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String phone;

	/** 이메일. */
	@Column(name = "email")
	@JsonView(value = ViewModel.DefaultView.class)
	private String email;
	
	/** 사용자 등급. */		
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "userlevel_id", nullable = true)
	})		
	private AuthLevel level;
    
	/** 대학교. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "university_seq", nullable = true)
	})    
	private University university;
    
	/** 학과정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "department_seq", nullable = true)
	})    
	private Department department;

	/**
	* @text
	* @author cjy
	* @since 2020-07-07 오후 2:12
	* @comments 트랙 정보 추가
	*
	**/
	@ManyToOne
	@JoinColumn(name = "course_seq")
	private Course course;


	/** 총사업비 지금 신청서 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "staff")
    @JsonIgnore
    private List<BudgetPlan> budgetPlans = new ArrayList<BudgetPlan>();

	/** 개설 프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "staff")
    @JsonIgnore
    private List<Program> programs = new ArrayList<Program>();
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "approveStaff")
	@JsonIgnore    
	@OrderBy("seq ASC")
	private List<Program> approveStaffs = new ArrayList<Program>();
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "receiptStaff")
	@JsonIgnore    
	@OrderBy("seq ASC")
	private List<Program> receiptStaffs = new ArrayList<Program>();

    /** 직원 메뉴 목록. */
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "staff")
    @OrderBy("seq ASC")
    //@JsonIgnore
    private List<StaffMenu> staffMenus = new ArrayList<StaffMenu>();


	/** 직위(직급)코드. */
	@Column(name = "position_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String positionCode;

	/** 직위(직급) 명칭. */
	//@Transient
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0011' and cc.id=position_code::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String positionName;

	@Column(name="inserted_position")
	private String insertedPosition;


	/**
	* @text
	* @author cjy
	* @since 2020-07-02 오후 12:41
	* @comments imageHeadShot = 도장 업로드
	*
	**/
	@Column(name = "image_sign" , columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String imageSign;


}
