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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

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
 * 공통 코드 정보 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setting")
public class Setting  extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 공통코드 정보. */
	@Id
	@SequenceGenerator(name = "setting_Seq", sequenceName = "setting_Seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "setting_Seq")
	private Long seq;
	
	/** 분류. */
	@Column(name = "classification", nullable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private String classification;
	
	/** Key. */
	@Column(name = "key", nullable = false)
	@JsonView(value = ViewModel.DefaultView.class)	
	private String key;

	/** 속성1. */
	@Column(name = "attribute1")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute1;
	
	/** 속성2. */
	@Column(name = "attribute2")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute2;
		
	/** 속성3. */
	@Column(name = "attribute3")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute3;
	
	/** 속성4. */
	@Column(name = "attribute4")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute4;
	
	/** 속성5. */
	@Column(name = "attribute5")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute5;

	/** 속성6. */
	@Column(name = "attribute6")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute6;
	
	/** 속성7. */
	@Column(name = "attribute7")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute7;
	
	/** 속성8. */
	@Column(name = "attribute8")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute8;
	
	/** 속성9. */
	@Column(name = "attribute9")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute9;
	
	/** 속성10. */
	@Column(name = "attribute10")
	@JsonView(value = ViewModel.DefaultView.class)
	private String attribute10;
	
}
