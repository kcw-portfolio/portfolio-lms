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
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.file.models.PDSPublicFile;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 공개 자료실 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pdspublic")

public class PDSPublic extends CustomAuditable<Long> implements Serializable  {
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** 공개 자료실 시퀀스. */
	@Id
	@SequenceGenerator(name = "pdspublic_seq", sequenceName = "pdspublic_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "pdspublic_seq")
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
	
	/** 공개 자료실 타이틀. */
	@Column(name = "title", length=255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String title;
	
	/** 공개 자료실 내용-저장 타입(0:Text, 1:Html). */
	@Column(name = "body_type", columnDefinition = "integer default 0")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer bodyType;
	
	/** 공개 자료실 내용-text 혹은 html 태그로 저장. */
	@Column(name = "body", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String body;

	/** 공개 자료실 파일 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "pDSPublic")
	@JsonView(value = ViewModel.DefaultView.class)
	//@JsonIgnore
    @OrderBy("seq ASC")
    private List<PDSPublicFile> pDSPublicFiles = new ArrayList<PDSPublicFile>();
	
	/** 작성자. */
	@Formula(" (select s.name from staff s where s.seq=inserted_id ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String writer;

}
