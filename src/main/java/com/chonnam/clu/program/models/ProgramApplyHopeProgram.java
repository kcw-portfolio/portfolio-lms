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
 * 학생 참여 희망 프로그램 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programapplyhopeprogram")
public class ProgramApplyHopeProgram extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@Transient
	public static String DEFAULT_FILTER = "seq,programApply[seq,student[seq,id,name],program[seq,id,name]],"
			+ "programApplyHopeProgram[seq,name],value";


	
	/** 학생 참여 희망 프로그램 시퀀스. */
	@Id
	@SequenceGenerator(name = "programapplyhopeprogram_seq", sequenceName = "programapplyhopeprogram_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programapplyhopeprogram_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 프로그램 이수 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "programapply_seq", nullable = false)
	})
	private ProgramApply programApply;
	
	/** 참여 희망프로그램. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "commoncode_seq", nullable = false)
	})    
	private CommonCode programApplyHopeProgram;
	
	/** 체크 value. */
	@Column(name = "value")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer value;
	
	
}
