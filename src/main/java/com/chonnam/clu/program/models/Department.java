package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.Formula;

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
 * 학부/학과 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "department")
public class Department extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_ORDER_STRING = "name:asc";
	
	/** 학부/학과. */
	@Id
	@SequenceGenerator(name = "department_seq", sequenceName = "department_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "department_seq")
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
	
	/** 화면표시 순서. */
	@Column(name = "display_order")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer displayOrder;

	/** 회원 목록. */
	/*
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "department")
    @JsonIgnore
    private List<Student> students = new ArrayList<Student>();
	*/
	/** 대학. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "university_seq", nullable = false)
   	})    
    private University university;
    
    /** 학부/학과  종류 코드. */
	@Column(name = "kind")
	@JsonView(value = ViewModel.DefaultView.class)
    private Integer kind;    
	
	/** 학부/학과  종류 이름. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0012' and cc.id=kind::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String kindName;
	
	/** 지원과정. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "course_seq", nullable = true)
   	})    
    private Course course;
    
	/** 학생. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "department")
    @JsonIgnore
    private List<Student> students = new ArrayList<Student>();
	
	/** 직원. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "department")
    @JsonIgnore
    private List<Staff> staffs = new ArrayList<Staff>();
	
	/** 직원연락망 목록. */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "department")
    @JsonIgnore
    private List<StaffContact> staffContacts = new ArrayList<StaffContact>();
	
	/** 프로그램 이수 정보 목록. */	
    @OneToMany(fetch = FetchType.LAZY , mappedBy = "department")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<ProgramApply> programApplies = new ArrayList<ProgramApply>();
}
