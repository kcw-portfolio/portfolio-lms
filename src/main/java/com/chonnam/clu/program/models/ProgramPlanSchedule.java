package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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

import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramChangeVO.Schedule;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 계획 주요일정 모델 클래스.
 */
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programplanschedule")
public class ProgramPlanSchedule extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 계획 주요일정 시퀀스. */
	@Id
	@SequenceGenerator(name = "programplanschedule_seq", sequenceName = "programplanschedule_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programplanschedule_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
	
	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name", nullable=true)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;
	
	/** 일자. */
	@Column(name = "start_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date startDate;
	
	/** 시간. */
	@Column(name = "start_time")
	@JsonView(value = ViewModel.DefaultView.class)
	private String startTime;
	
	/** 내용. */
	@Column(name = "description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;
	
	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "programplandetail_seq", nullable = true)
	})    
	private ProgramPlanDetail programPlanDetail;

	
	@Builder
	public ProgramPlanSchedule(String startDate,String startTime,ProgramPlanDetail programPlanDetail,String note,String description)  {
		
		SimpleDateFormat format = new SimpleDateFormat("YYYY-MM-dd");
		super.setNote(note);
		this.description = description;
		this.programPlanDetail = programPlanDetail;
		this.startTime = startTime;
		try {
			this.startDate = format.parse(startDate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public ProgramChangeVO.Schedule toDto(){
		return Schedule.builder().programPlanSchedule(this).build();
		
	}
	
	
	
	
}
