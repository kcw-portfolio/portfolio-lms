package com.chonnam.clu.program.models;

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
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 장학금 신청 상세 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "awardapplydetail")
public class AwardApplyDetail extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙이름(오름차순), 학부/학과이름(오름차순), 이름(오름차순), 시퀀스(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "universityName:asc,courseName:asc,departmentName:asc,studentName:asc,seq:asc";

	
	/** 장학금 신청 상세. */
	@Id
	@SequenceGenerator(name = "awardapplydetail_seq", sequenceName = "awardapplydetail_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "awardapplydetail_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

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
	
	/** 구분 코드. */
	@Column(name = "classification")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer classification;
	
	/** 구분 명칭. */
	//@Transient	
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0013' and cc.id=classification::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String classificationName;
	
	/** 대학교이름. */
	@Column(name = "university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityName;	
	
	/** 트랙 이름. */
	@Column(name = "course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseName;
	
	/** 학부/학과 이름. */
	@Column(name = "department_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String departmentName;
	
	/** 학생 이름. */
	@Column(name = "student_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String studentName;
	
	/** 학번. */
	@Column(name = "student_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String studentNo;	
	
	/** 전화번호. */
	@Column(name = "phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String phone;	
	
	/** 이메일. */
	@Column(name = "email")
	@JsonView(value = ViewModel.DefaultView.class)
	private String email;	
	
	/** 은행이름. */
	@Column(name = "bank")
	@JsonView(value = ViewModel.DefaultView.class)
	private String bank;
	
	/** 계좌번호. */
	@Column(name = "account")
	@JsonView(value = ViewModel.DefaultView.class)
	private String account;
	
	/** 금액. */
	@Column(name = "amount")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double amount;
	
	/** 장학금 신청서 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "awardapply_seq", nullable = true)
	})    
	private AwardApply awardApply;
	
	/** 장학금 신청 정보. */
	/*
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "programapply_seq", nullable = true)
	})    
	private ProgramApply programApply;
	*/
}
