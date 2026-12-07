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


/**
 * 권한별 메뉴 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "auth_level_menu")
public class AuthLevelMenu  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "menuFunction.menu.displayOrder:asc";

	@Transient
	public static String DEFAULT_FILTER = "seq,level[id,name],menuFunction[seq,menu[seq,id,name,depth,displayOrder,path,menuFunctions],function[seq,id,name]],value,useClass";
	
	/** 권한별 메뉴시퀀스. */
	@Id
	@SequenceGenerator(name = "auth_level_menu_seq", sequenceName = "auth_level_menu_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "auth_level_menu_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 권한. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "user_auth_level_id", nullable = false)
	})    	
	private AuthLevel  level;
	
	/** 메뉴 프로그램 기능. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "menu_function_seq", nullable = false)
	})    
	private MenuFunction menuFunction;

}
