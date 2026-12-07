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
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.chonnam.clu.program.dto.ProgramChangeVO.Period;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 계획 세부 프로그램 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "programplandetail")
public class ProgramPlanDetail extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 프로그램 계획 세부 프로그램 시퀀스. */
	@Id
	@SequenceGenerator(name = "programplandetail_seq", sequenceName = "programplandetail_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programplandetail_seq")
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
	
	/** 기간(일시). */
	@Column(name = "period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String period;
	
	/** 장소. */
	@Column(name = "detail_place")
	@JsonView(value = ViewModel.DefaultView.class)
	private String detailPlace;
	
	/** 참석. */
	@Column(name = "participatiants")
	@JsonView(value = ViewModel.DefaultView.class)
	private String participatiants;
	
	/** 주요안건. */
	@Column(name = "agenda")
	@JsonView(value = ViewModel.DefaultView.class)
	private String agenda;
	
	/** 향후계획. */
	@Column(name = "future_plan")
	@JsonView(value = ViewModel.DefaultView.class)
	private String futurePlan;
	
	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_seq", nullable = true)
	})    
	private Program program;

	@OneToMany(fetch = FetchType.LAZY , mappedBy = "programPlanDetail")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<ProgramPlanSchedule> programPlanSchedules = new ArrayList<ProgramPlanSchedule>();
	
	
	public ProgramPlanDetail(Long seq) {
		this.seq = seq;
	}
	
	
	public void applyContentFromPeriod(List<Period> periods) {
		
		Period period = periods.get(0);
		this.setAgenda(period.getAgenda());
		this.setParticipatiants(period.getParticipatiants());
		this.setFuturePlan(period.getFuturePlan());
		this.setDetailPlace(period.getDetailPlace());
		this.setPeriod(period.getPeriod());
		
	}
	
	
	
}
