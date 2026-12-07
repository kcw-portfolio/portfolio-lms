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
 * 학생 참여 희망 프로그램 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "studenthopeprogram")
public class StudentHopeProgram extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 학생 참여 희망 프로그램 시퀀스. */
	@Id
	@SequenceGenerator(name = "studenthopeprogram_seq", sequenceName = "studenthopeprogram_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "studenthopeprogram_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 학생. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "student_seq", nullable = false)
	})    
	@JsonIgnore
	private Student student;
	
	/** 희망프로그램. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "commoncode_seq", nullable = false)
	})    
	private CommonCode hopeProgram;
	
	/** 체크 value. */
	@Column(name = "value")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer value;
	
	
}
