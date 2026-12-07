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
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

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
 * 프로그램 보고서(중간,최종보고서) 세부 내용 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programreportdescription")
public class ProgramReportDescription extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 보고서(중간,최종보고서) 세부 내용 seq. */
	@Id
	@SequenceGenerator(name = "programreportdescription_seq", sequenceName = "programreportdescription_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programreportdescription_seq")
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
	
	/** 내용. */
	@Column(name = "description", columnDefinition="TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;
	
	/** 프로그램 보고서 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "programreport_seq", nullable = true)
	})    
	private ProgramReport programReport;
	

}
