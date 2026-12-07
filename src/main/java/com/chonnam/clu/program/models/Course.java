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
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.budget.models.BudgetPlan;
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
 * 지원과정 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "course")
public class Course extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "seq:asc";
	
	/** 지원과정시퀀스. */
	@Id
	@SequenceGenerator(name = "course_seq", sequenceName = "course_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "course_seq")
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

	/** 화면표시 순서. */
	@Column(name = "display_order")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer displayOrder;
	
	/** 전공 목록. */	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
    @JsonIgnore
    private List<Department> departments = new ArrayList<Department>();
	
	/** 회원 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
    @JsonIgnore
    private List<Student> students = new ArrayList<Student>();
	
	/** 프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
    @JsonIgnore
    private List<Program> programs = new ArrayList<Program>();
	
	/** 총사업비 지금 신청서 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
    @JsonIgnore
    private List<BudgetPlan> budgetPlans = new ArrayList<BudgetPlan>();
	
	/** 프로그램 이수 정보 목록. */	
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<ProgramApply> programApplies = new ArrayList<ProgramApply>();
	
}
