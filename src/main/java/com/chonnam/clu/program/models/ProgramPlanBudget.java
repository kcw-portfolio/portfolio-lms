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
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.chonnam.clu.file.models.ProgramOnlineFile;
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
 * 프로그램 계획 소요 예산 모델 클래스.
 */

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programplanbudget")
public class ProgramPlanBudget extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 계획 소요 예산 시퀀스. */
	@Id
	@SequenceGenerator(name = "programplanbudget_seq", sequenceName = "programplanbudget_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programplanbudget_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
	
	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name", nullable=true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;
	
	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_seq", nullable = true)
	})    
	private Program program;
	
	/** 예산비목. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_plan_budget_seq", nullable = true)
	})    
    private CommonCode programPlanBudget;  
        
    /** 수량. */
    @Column(name = "quantity")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double quantity;
    
    /** 단가. */
    @Column(name = "unit_price")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double unitPrice;
    
    /** 횟수. */
    @Column(name = "times")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double times;
    
    /** 금액. */
    @Column(name = "amount")
	@JsonView(value = ViewModel.DefaultView.class)
    private Double amount;

	/** 산출내역 (단가 * 수량 = 금액). */
	@Column(name = "output")
	@JsonView(value = ViewModel.DefaultView.class)
	private String output;
	
	@Builder
	public ProgramPlanBudget(Program program,CommonCode programPlanBudget,Double quantity,Double unitPrice,String output,Double amount) {
		this.program = program;
		this.programPlanBudget = programPlanBudget;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.output = unitPrice +"x"+ quantity + "="+unitPrice *quantity;
		this.amount = unitPrice*quantity;
		
	}
	
}
