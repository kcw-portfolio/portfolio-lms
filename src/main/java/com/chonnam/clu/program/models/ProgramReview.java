package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import com.chonnam.clu.program.models.University.UniversityBuilder;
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
 * 프로그램 활동 수기 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programreview")
public class ProgramReview extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순), 학생이름(오름차순), seq(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "programApply.program.annual.name:desc,"
			+ "programApply.program.university.name:asc,programApply.program.course.seq:asc,"
			+ "programApply.program.name:asc,programApply.name:asc,seq:asc";

	
	/** 프로그램 활동 수기 Seq. */
	@Id
	@SequenceGenerator(name = "programreview_seq", sequenceName = "programreview_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programreview_seq")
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
	
	/** 활동내용. */
	@Column(name = "description", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;
	
	/** 학생소감. */
	@Column(name = "impression", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String impression;
	
	/** API url. */
	@Column(name = "url", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String url;
	
	/** 프로그램 신청 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "programapply_seq", nullable = true)
	})    
	private ProgramApply programApply;

}
