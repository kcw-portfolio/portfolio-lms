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


/**
 * 관리자 메뉴 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "staff_menu")
public class StaffMenu  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 관리자 메뉴시퀀스. */
	@Id
	@SequenceGenerator(name = "staff_menu_seq", sequenceName = "staff_menu_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "staff_menu_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 직원. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "staff_seq", nullable = false)
	})    
	@JsonIgnore
	private Staff staff;
	
	/** 메뉴 프로그램 기능. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "menu_function_seq", nullable = false)
	})    
	private MenuFunction menuFunction;
	
	/** 사용여부(0 : 미사용, 1 : 사용). */
	@Column(name = "value")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer value;

}
