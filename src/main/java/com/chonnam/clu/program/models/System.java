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
 * 시스템 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system")
public class System extends CustomAuditable<Long> implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/**시스템 정보 시퀀스. */
	@Id
	@SequenceGenerator(name = "system_seq", sequenceName = "system_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "system_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 사업단 이름. */
	@Column(name = "name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 사업단 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;
	
	/** 사업 이름. */
	@Column(name = "business_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessName;

	/** 사업 영문이름. */
	@Column(name = "business_name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessNameEn;
	
	/** 단장 이름. */	
	@Column(name = "business_manager_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessManagerName;
	
	/** 단장 영문이름. */
	@Column(name = "business_manager_name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessManagerNameEn;
	
	/** 단장 사진. */
	@Column(name = "business_manager_image", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessManagerImage;
	
	/** 사업단 직인 . */
	@Column(name = "business_team_sign_image", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessTeamSignImage;
	
	/** 전화번호. */
	@Column(name = "phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String phone;
		
	/** 팩스. */
	@Column(name = "fax")
	@JsonView(value = ViewModel.DefaultView.class)
	private String fax;
	
	/** 이메일. */	
	@Column(name = "email")
	@JsonView(value = ViewModel.DefaultView.class)
	private String email;
	
	/** 우편번호. */
	@Column(name = "zip_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String zipCode;
	
	/** 주소. */	
	@Column(name = "address")
	@JsonView(value = ViewModel.DefaultView.class)
	private String address;
	
	/** 사업 시작일. */
	@Column(name = "business_start_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessStartDate;
	
	/** 사업 종료일. */	
	@Column(name = "business_end_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessEndDate;
	
	//사업단 소개
	@Column(name = "description", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;
	
	//관리자 회원 가입 인증용 키
	@Column(name = "key", nullable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private String key;
	
	//총괄관리자 회원 가입 인증용 키
	@Column(name = "super_key", nullable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private String superKey;

	//현재일시
	@Transient
	@JsonView(value = ViewModel.DefaultView.class)
	private Date currentDate;
			
}
