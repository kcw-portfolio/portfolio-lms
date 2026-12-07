package com.chonnam.clu.program.models;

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
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 직원연락망 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "staffcontact")
public class StaffContact extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 학부/학과 이름(오름차순), 학생이름(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "affiliationId:asc,name:asc";


	/** 직원연락망 Seq. */
	@Id
	@SequenceGenerator(name = "staffcontact_seq", sequenceName = "staffcontact_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "staffcontact_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 연락망 소속 코드(1:운영위원회, 2:실무자 , 3:사업추진위원회, 4:. 자체평가위원회*/
	@Column(name = "affiliation_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer affiliationId;
	
	/** 연락망 소속 명칭(1:운영위원회, 2:실무자 , 3:사업추진위원회, 4:. 자체평가위원회*/
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0010' and cc.id=affiliation_id::VARCHAR ) ")
//	@Formula(" (select cc.name from commoncode cc where cc.seq = affiliation_id ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String affiliationName;
		
	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name", nullable = true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 연락처. */
	@Column(name = "phone", nullable = true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String phone;
	
	/** 모바일연락처. */
	@Column(name = "mobile")
	@JsonView(value = ViewModel.DefaultView.class)
	private String mobile;
	
	/** 이메일. */
	@Column(name = "email", nullable = true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String email;
	
	/** 직급(직위)-통합코드. */
	@Column(name = "job_title_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer jobTitleId;
	
	/** 직급(직위) 명칭. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0011' and cc.id=job_title_id::VARCHAR ) ")	
//	@Formula(" (select cc.name from commoncode cc where cc.seq =job_title_id ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String jobTitleName;
	
	/** 부서 명칭. */
	@Column(name = "department_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String departmentName;
	
	/** 대학. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "university_seq", nullable = true)
   	})    
    private University university;
    
	/** 학부/학과. */
    @ManyToOne
   	@JoinColumns({
   		@JoinColumn(name = "department_seq", nullable = true)
   	})    
    private Department department; 
}
