package com.chonnam.clu.budget.models;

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

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.CustomAuditable;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 총사업비 지급 신청 상세 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "budgetplandetail")
public class BudgetPlanDetail extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 총사업비 지급 신청 상세 시퀀스. */
	@Id
	@SequenceGenerator(name = "budgetplandetail_seq", sequenceName = "budgetplandetail_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "budgetplandetail_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

    /** 총사업비 지급 신청 정보. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "budget_plan_seq", nullable = true)
   	})    
    private BudgetPlan budgetPlan;
    
    /** 구분 코드(0:프로그램 개발 운영비, 1:장학금). */
	@Column(name = "classification")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer classification;
	
	/** 구분 명칭. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='2' and cc.middle_code='0004' and cc.id=classification::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String classificationName;
	
	/** 프로그램 비목. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_budget_seq", nullable = true)
	})    
    private CommonCode programBudget;  
    
    /** 예산액. */
    @Column(name = "budget_amount")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double budgetAmount;
    
    /** 잔액. */
    //@Column(name = "budget_remain")
    @Formula(" (select bpd.budget_amount from budgetplandetail bpd where bpd.seq =seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double budgetRemain;
    
    
    //순환 참조 오류 주석
    /*
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "budgetPlanDetail")
	@JsonIgnore
    @OrderBy("seq ASC")
    private List<Program> Programs = new ArrayList<Program>();
    */
	
}
