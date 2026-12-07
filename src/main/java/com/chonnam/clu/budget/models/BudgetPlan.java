package com.chonnam.clu.budget.models;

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
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.program.models.Staff;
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
 * 총사업비 지급 신청 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "budgetplan")
public class BudgetPlan extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "annual.name:asc,university.name:asc,course.seq:asc";

	/** 총사업비 지급 신청 시퀀스. */
	@Id
	@SequenceGenerator(name = "budgetplan_seq", sequenceName = "budgetplan_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "budgetplan_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 차년도 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "annual_seq", nullable = true)
   	})    
    private Annual annual;
    
    /** 대학교 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "university_seq", nullable = true)
   	})    
    private University university;
    
    /** 트랙 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "course_seq", nullable = true)
   	})    
    private Course course;
    
    /** 신청자 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "staff_seq", nullable = true)
   	})    
    private Staff staff;
    
    /** 신청자 직위. */
    private String staffJobTitle;
    
    /** 신청자 이름. */
    private String staffName;

	/** 사업이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 상태코드. */
	@Column(name = "status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer status;
	
	/** 상태 명칭. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='2' and cc.middle_code='0003' and cc.id=status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String StatusName;

	/** 총사업비 지급 신청서 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "budgetPlan")
    @JsonIgnore
    private List<BudgetPlanDetail> budgetPlanDetails = new ArrayList<BudgetPlanDetail>();
	
	/** 소계 예산액-장학금 제외. */
	@Formula(" (select sum(bpd.budget_amount) from budgetplandetail bpd, budgetplan bp where bpd.budget_plan_seq = bp.seq and bp.seq =seq and bpd.program_budget_seq <> (select cc.seq from commoncode cc where cc.class_code ='2' and cc.middle_code='0002' and cc.name='장학금'  )) ")@JsonView(value = ViewModel.DefaultView.class)
	private Double budgetAmount;
	
	/** 소계 잔액-장학금 제외. */
	@Formula(" (select sum(bpd.budget_amount) from budgetplandetail bpd, budgetplan bp where bpd.budget_plan_seq = bp.seq and bp.seq =seq and bpd.program_budget_seq <> (select cc.seq from commoncode cc where cc.class_code ='2' and cc.middle_code='0002' and cc.name='장학금'  )) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double budgetRemain;
	
	/** 총예산액. */
	@Formula(" (select sum(bpd.budget_amount) from budgetplandetail bpd, budgetplan bp where bpd.budget_plan_seq = bp.seq and bp.seq =seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double budgetTotalAmount;
	
	/** 총잔액. */
	@Formula(" (select sum(bpd.budget_amount) from budgetplandetail bpd, budgetplan bp where bpd.budget_plan_seq = bp.seq and bp.seq =seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double budgetTotalRemain;
}
