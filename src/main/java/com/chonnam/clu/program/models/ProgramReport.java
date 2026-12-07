package com.chonnam.clu.program.models;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.PrePersist;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.chonnam.clu.file.models.ProgramReportFile;
import com.chonnam.clu.program.dto.ProgramReportView;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 보고서(중간,최종보고서) 모델 클래스.
 */


@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "programreport")
public class ProgramReport extends CustomAuditable<Long> implements Serializable  {


	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순), 프로그램Seq(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "program.annual.name:desc,program.university.name:asc,program.course.seq:asc,program.name:asc,program.seq:asc,degree:asc";

	/** 프로그램 보고서(중간,최종보고서) seq. */
	@Id
	@SequenceGenerator(name = "programreport_seq", sequenceName = "programreport_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "programreport_seq")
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

	/*제출 일자 */
	@Column(name="submit_date")
	private String submitDate;

	/*제출자*/
	@Column(name="sender")
	private String sender;

	/*제출자 소속*/
	@Column(name = "sender_group")
	private String senderGroup;

	/*제출자 연락처*/
	@Column(name="sender_phone")
	private String senderPhone;

	/*제출자 직위*/
	@Column(name="sender_position")
	private String senderPosition;

	/* 보고서 타입*/
	@Enumerated
	private ReportType reportType;

	/*보고서 차수*/
	@Column(name="degree")
	private Integer degree;

	/*보고서 수정 가능 여부*/
	/* 1: 가능 0: 불가*/
	@Column(name="flag")
	private Integer flag;

	/*보고서 내용*/
	@Embedded
	private ReportContent content;

	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumn(name = "program_seq")
	private Program program;


	/** 프로그램 보고서  - 지출내용(중간, 최종). */
	@OneToMany(fetch = FetchType.EAGER , mappedBy = "programReport",cascade = CascadeType.REMOVE)
    @OrderBy("seq ASC")
    private List<ProgramReportCost> programReportCosts = new ArrayList<>();

	@OneToMany(fetch = FetchType.LAZY,mappedBy = "programReport",cascade = CascadeType.REMOVE)
	@OrderBy("seq ASC")
	private List<ProgramReportImage> images = new ArrayList<>();

	/** 프로그램 보고서  - 보고서 파일(중간, 최종). */
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "programReport",cascade = CascadeType.REMOVE)
	@JsonIgnore
    @OrderBy("seq ASC")
    private List<ProgramReportFile> programReportFiles = new ArrayList<ProgramReportFile>();


	public boolean isProgressType(ReportType reportType){

		switch (reportType){
			case COMPLETE:
				return false;
			case PROGRESS:
				return  true;
		}
		return false;
	}

	@Transient
	@JsonIgnore
	private SimpleDateFormat submitFormat = new SimpleDateFormat("yyyy-MM-dd");

	@PrePersist
	protected void saveSubmitDate(){
		Calendar time = Calendar.getInstance();
		submitDate = submitFormat.format(time.getTime());

	}
	public void completeReportDegree(){
		this.degree = 0;
	}
	public static ReportType completeReportTypeInstance(){
		return ReportType.COMPLETE;
	}

	public static ReportType progressReportTypeInstance(){
		return ReportType.PROGRESS;
	}

	public static int FIRST_DEGREE(){
		return 1;
	}
	public static int LAST_DEGREE(){
		return 0;
	}

	public boolean checkStatus(){
		return program.getProgramStatus()==3;
	}

	public boolean defaultResult(){
		return false;
	}

	public void summaryCosts(){
		if(!costIsEmpty()) {
			double summary = programReportCosts.stream().mapToDouble(x -> x.getAmount()).sum();
			DecimalFormat df = new DecimalFormat("#,###");
			String output = df.format(summary/*/1000*/)/*+"천원"*/;
			//String output = df.format(summary)+"천원";
			ProgramReportCost cost = ProgramReportCost.builder().budgetName("총 계").amount(summary).output(output).build();
			this.programReportCosts.add(cost);
		}
	};

	public boolean costIsEmpty(){
		return programReportCosts.size()==0;
	}

	public int previousDegree(){
		return this.degree -1;
	}

	public ProgramReport toPossibleModify(){
		this.flag= 1;
		return this;
	}
	public ProgramReport toImpossibleModify(){
		this.flag = 0;
		return this;
	}

	public boolean canIModify(){
		if(this.flag==1){
			return true;
		}else{
			return false;
		}
	}

	public ProgramReportView toView(){

		String period = getProgram().transFormRecruitDate();
		String type= reportTypeToString();
		String degree = degreeToString();

		return ProgramReportView.builder().seq(seq).
											type(type).
				 							degree(degree).
											period(period).
											phone(senderPhone)
											.programName(getProgram().getName()).
											sender(sender)
											.submitDate(submitDate).build();
	}


	public String reportTypeToString(){

		switch (reportType){
			case PROGRESS:
				return "중간보고서";
			case COMPLETE:
				return "최종보고서";
			default:
				return null;
		}

	}

	public String degreeToString(){
		return degree+" "+"차 보고서";

	}

}
