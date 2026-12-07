package com.chonnam.clu.program.models;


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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 연차관리 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "annual")
public class Annual extends CustomAuditable<Long> implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	@Transient
	public static String DEFAULT_ORDER_STRING = "name:asc";
	
	/**연차관리 시퀀스. */
	@Id
	@SequenceGenerator(name = "annual_seq", sequenceName = "annual_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "annual_seq")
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

	/** 기간 From. */
	@Column(name = "start_date")
	//@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	@JsonView(value = ViewModel.DefaultView.class)
	private Date startDate;
	

	/** 기간 To. */
	@Column(name = "end_date")
	//@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	@JsonView(value = ViewModel.DefaultView.class)
	private Date endDate;
	
	/** 총사업비 지금 신청서 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "annual")
    @JsonIgnore
    private List<BudgetPlan> budgetPlans = new ArrayList<BudgetPlan>();

	/** 프로그램 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "annual")
    @JsonIgnore
    private List<Program> programs = new ArrayList<Program>();

}
