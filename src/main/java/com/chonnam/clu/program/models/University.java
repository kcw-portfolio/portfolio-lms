package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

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
 * 대학교 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "university")
public class University  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "name:asc";

	@Transient
	public static String DEFAULT_FILTER = "seq,id,name";

	/** 대학교시퀀스. */
	@Id
	@SequenceGenerator(name = "university_seq", sequenceName = "university_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "university_seq")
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

	/** 한글 약어. */
	@Column(name = "name_alias")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameAlias;

	/** 영문 약어. */
	@Column(name = "name_alias_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEnAlias;
	
	/** 화면표시 순서. */
	@Column(name = "display_order")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer displayOrder;
	
	/** 학부/학과 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "university")
    @JsonIgnore
    private List<Department> departments = new ArrayList<Department>();
	
	/** 프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "university")
    @JsonIgnore
    private List<Program> programs = new ArrayList<Program>();
	
	/** 직원. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "university")
    @JsonIgnore
    private List<Staff> staffs = new ArrayList<Staff>();
	
	/** 총사업비 지금 신청서 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "university")
    @JsonIgnore
    private List<BudgetPlan> budgetPlans = new ArrayList<BudgetPlan>();

	/** 직원연락망 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "university")
    @JsonIgnore
    private List<StaffContact> staffContacts = new ArrayList<StaffContact>();

}
