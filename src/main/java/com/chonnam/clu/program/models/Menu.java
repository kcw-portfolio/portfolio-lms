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
 * 메뉴 기능 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu_item")
public class Menu extends CustomAuditable<Long> implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/**메뉴 기능 시퀀스. */
	@Id
	@SequenceGenerator(name = "menu_item_seq", sequenceName = "menu_item_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "menu_item_seq")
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

	/** 깊이. */
	@Column(name = "depth")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer depth;
	
	/** 표시순서. */
	@Column(name = "display_order")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer displayOrder;
	
	/** url path. */
	@Column(name = "path")
	@JsonView(value = ViewModel.DefaultView.class)
	private String path;
    
	//프로그램 기능
	/*
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "menu")        
    @OrderBy("seq ASC")
	@JsonIgnore
    private List<MenuFunction> menuFunctions = new ArrayList<MenuFunction>();
    */
	
}
