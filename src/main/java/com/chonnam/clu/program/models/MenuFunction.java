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
 *  메뉴 프로그램 기능 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_function")
public class MenuFunction extends CustomAuditable<Long> implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/**메뉴 프로그램 기능 시퀀스. */
	@Id
	@SequenceGenerator(name = "menu_function_seq", sequenceName = "menu_function_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "menu_function_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 메뉴 정보. */
    @ManyToOne
    @JoinColumn(name = "menu_item_seq")
    private Menu menu;

	/** 프로그램 정보. */
    @ManyToOne
    @JoinColumn(name = "function_item_seq")
    private Function function;

}
