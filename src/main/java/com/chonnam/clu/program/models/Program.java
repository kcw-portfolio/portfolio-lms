package com.chonnam.clu.program.models;

import static java.util.Objects.nonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.file.models.ProgramOnlineFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 프로그램 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "program")
public class Program extends CustomAuditable<Long> implements Serializable {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순), 프로그램Seq(오름차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "annual.name:desc,university.name:asc,course.seq:asc,name:asc,seq:asc";

	@Transient
	public static String DEFAULT_FILTER = "seq,id,name,nameEn,programCode,programStatusName,scheduleStartDate,scheduleEndDate,scheduleDate,resubmissionStatusName,"
			+ "university[seq,name],course[seq,name],annual[seq,name],courseName,inserted,updated,useClass";

	/** 프로그램시퀀스. */
	@Id
	@SequenceGenerator(name = "program_seq", sequenceName = "program_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;

	/** 아이디. */
	@Column(name = "id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "name", nullable = false)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;

	/** 사전 모집 타이틀. */
	@Column(name = "title", length = 255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String title;

	/** 사전 모집 내용-저장 타입(0:Text, 1:Html). */
	@Column(name = "body_type")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer bodyType;

	/** 사전 모집 내용-text 혹은 html 태그로 저장. */
	@Column(name = "body", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String body;

	/** 사전모집기간 시작일. */
	@Column(name = "recruit_start_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date recruitStartDate;

	/** 사전모집기간 종료일. */
	@Column(name = "recruit_end_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date recruitEndDate;

	/** 프로그램 일정 시작일. */
	@Column(name = "schedule_start_date")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
	private Date scheduleStartDate;

	/** 프로그램 일정 종료일. */
	@Column(name = "schedule_end_date")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
	private Date scheduleEndDate;
	
	/** 프로그램 일정 기간(yyyy-MM-dd~yyyy-MM-dd). null 인겨우는 자동으로 공백으로 변환됨 */
	@Formula(value = " concat(TO_CHAR(schedule_start_date,'yyyy-MM-dd'),' ~ ', TO_CHAR(schedule_end_date,'yyyy-MM-dd')) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String scheduleDate;

	/** 주요내용. */
	@Column(name = "description", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String description;

	/** 담당교수. */
	@Column(name = "professor_name", length = 150)
	@JsonView(value = ViewModel.DefaultView.class)
	private String professorName;

	/** 진행장소. */
	@Column(name = "place", length = 255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String place;

	/** 모집정원. */
	@Column(name = "member_count")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer memberCount;

	/** 프로그램 개설 신청 인원. */
	// @Formula(" (select count(*) from programapply pa, program p, student s where
	// pa.program_seq = p.seq and pa.student_seq = s.seq and pa.program_seq=seq and
	// (s.apply_kind=0 or s.apply_kind=1) ) ")
	@Formula(" (select count(*) from programapply pa, program p where pa.program_seq = p.seq and pa.program_seq=p.seq and (pa.apply_kind=0 or pa.apply_kind=1) and p.seq=seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer applyCount;

	/** 프로그램 변경 신청 인원. */
	// @Formula(" (select count(*) from programapply pa, program p, student s where
	// pa.program_seq = p.seq and pa.student_seq = s.seq and pa.program_seq=p.seq
	// and (s.apply_kind=2) ) ")
	@Formula(" (select count(*) from programapply pa, program p where pa.program_seq = p.seq and pa.program_seq=p.seq and (pa.apply_kind=2) and p.seq=seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer changeApplyCount;

	/** 참여대상 대학 리스트. */
	@Column(name = "member_condition_university", length = 150)
	@JsonView(value = ViewModel.DefaultView.class)
	private String memberConditionUniversity;

	/** 참여대상 트랙 리스트. */
	@Column(name = "member_condition_course", length = 150)
	@JsonView(value = ViewModel.DefaultView.class)
	private String memberConditionCourse;

	/** 참여대상 학과 리스트. */
	@Column(name = "member_condition_department", length = 150)
	@JsonView(value = ViewModel.DefaultView.class)
	private String memberConditionDepartment;

	/** 연계 공공기관 및 산업체. */
	@Column(name = "relation_name", length = 255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String relationName;

	/** 산업체 협력 내용-통합코드Seq. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "program_cooperation_seq", nullable = true) })
	private CommonCode cooperation;

	/** 산업체 협력 내용(기타내용). */
	@Column(name = "cooperation_name", length = 255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String cooperationName;

	/** 기타참가자. */
	@Column(name = "etc_participant", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String etcParticipant;

	/** 프로그램 분류-통합코드Seq. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "program_classification_seq", nullable = true) })
	private CommonCode programClassification;

	/** 사업계획반영 프로그렘 총괄 분류-통합코드Seq. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "business_program_seq", nullable = true) })
	private CommonCode businessProgram;

	/** 차년도 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "annual_seq", nullable = true) })
	private Annual annual;

	/** 대학교. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "university_seq", nullable = true) })
	private University university;

	/** 지원과정(트랙). */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "course_seq", nullable = true) })
	private Course course;

	@Column(name = "course_code")
	private String courseCode;

	@Column(name = "course_name")
	private String courseName;

	/** 학과. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "department_seq", nullable = true) })
	private Department department;

	/** 프로그램(하). */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "program_parent_seq", nullable = true) })
	private CommonCode programParent;

	/** 신청일자. */
	@Column(name = "apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date applyDate;

	/** 프로그램 개설(신청)자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "staff_seq", nullable = true) })
	private Staff staff;

	/** 취소신청 일자. */
	@Column(name = "cancel_apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date cancelApplyDate;

	/** 취소신청자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "cancel_apply_staff_seq", nullable = true) })
	private Staff cancelApplyStaff;

	/** 승인/미승인일자. */
	@Column(name = "approve_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date approveDate;

	/** 프로그램 승인자/미승인자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "approve_staff_seq", nullable = true) })
	private Staff approveStaff;

	/** 승인/미승인 내용. */
	@Column(name = "approve_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String approveDescription;

	/** 취소신청 승인/미승인일자. */
	@Column(name = "cancel_approve_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date cancelApproveDate;

	/** 취소신청 승인자/미승인자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "cancel_approve_staff_seq", nullable = true) })
	private Staff cancelApproveStaff;

	/** 취소신청 승인/미승인 내용. */
	@Column(name = "cancel_approve_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String cancelApproveDescription;

	/** 접수/반려일자. */
	@Column(name = "receipt_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date receiptDate;

	/** 접수일자별 순서. */
	@Column(name = "receipt_date_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer receiptDateSeq;

	/** 프로그램 접수자/반려자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "receipt_staff_seq", nullable = true) })
	private Staff receiptStaff;

	/** 접수/반려 내용. */
	@Column(name = "receipt_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String receiptDescription;

	/** 취소신청 접수/반려일자. */
	@Column(name = "cancel_receipt_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date cancelReceiptDate;

	/** 취소신청 접수자/반려자 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "cancel_receipt_staff_seq", nullable = true) })
	private Staff cancelReceiptStaff;

	/** 취소신청 접수/반려 내용. */
	@Column(name = "cancel_receipt_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String cancelReceiptDescription;

	/** 프로그램상태. */
	@Column(name = "program_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer programStatus;

	/** 프로그램상태 명칭. */
	// @Transient
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='p006' and cc.id=program_status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programStatusName;

	/** 프로그램 번호. */
	@Column(name = "program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programCode;

	/** 구코드 기간 미포함. */
	@Column(name = "old_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCode;

	/** 구코드 기간 포함. */
	@Column(name = "old_program_code_period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramCodePeriod;

	/** 구 프로그램명. */
	@Column(name = "old_program_name", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String oldProgramName;

	/** 총예산액. */
	@Formula(" (select sum(ppb.amount) from programplanbudget ppb, program p where ppb.program_seq = p.seq and p.seq =seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double planBudgetTotalAmount;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramOnlineFile> programOnlineFiles = new ArrayList<ProgramOnlineFile>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramPlanDetail> programPlanDetails = new ArrayList<ProgramPlanDetail>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramPlanBudget> programPlanBudgets = new ArrayList<ProgramPlanBudget>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramPlanFile> programPlanFiles = new ArrayList<ProgramPlanFile>();

	/** 온라인 신청 가능여부.(false:불가능, true:가능) */
	@Transient
	@JsonView(value = ViewModel.DefaultView.class)
	private Boolean active;

	/*
	 * value: ChangeStatus Enum 참고 
	 */
	@Column(name = "change_status")
	private Integer changeStatus;

	/** 총사업비 지급신청서 상세 정보. */
	@ManyToOne
	@JoinColumns({ @JoinColumn(name = "budgetplandetail_seq", nullable = true) })
	private BudgetPlanDetail budgetPlanDetail;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<AwardApply> awardApplies = new ArrayList<AwardApply>();

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "program")
	@JsonIgnore
	@OrderBy("seq ASC")
	private List<ProgramReport> programReports = new ArrayList<ProgramReport>();

	/** 만족도 조사 기간 시작일. */
	@Column(name = "template_satisfaction_start_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date templateSatisfactionStartDate;

	/** 만족도 조사 기간 종료일. */
	@Column(name = "template_satisfaction_end_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date templateSatisfactionEndDate;

	/** 만족도 템플릿 json 데이터. */
	@Column(name = "template_satisfaction", columnDefinition = "TEXT")
	@JsonView(value = ViewModel.DefaultView.class)
	private String templateSatisfaction;

	/** 만족도 참여 인원. */
	@Formula(" ( select CASE WHEN count(*) IS NULL THEN 0 ELSE count(*) END "
			+ " from programapply pa, satisfaction s, program p " + " where pa.seq = s.programapply_seq "
			+ " and pa.program_seq=p.seq " + " and s.submit_date is not null " + " and p.seq=seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer satisfactionCount;

	/** 만족도 참여 인원의 총합계 점수. => 총평균 변경 */
//	@Formula(" ( select CASE WHEN sum(sd.satisfaction_num) IS NULL THEN 0 ELSE sum(sd.satisfaction_num) END "
//			+ " from programapply pa, satisfaction s, satisfaction_detail sd, program p "
//			+ " where pa.seq = s.programapply_seq " + " and pa.program_seq=p.seq " + " and s.seq=sd.satisfaction_seq "
//			+ " and s.submit_date is not null " + " and p.seq=seq ) ")
	@Formula(" ( select COALESCE(totalAvg(seq),0)) ")
//	@Formula(" ( create or replace function totalAvg(n bigint) " + 
//			" returns double precision as $result$ " + 
//			" declare \r\n" + 
//			"	total double precision:= 0.0; " + 
//			"	a double precision:= 0.0; " + 
//			"	i double precision:= 0.0; " + 
//			"	j double precision:= 0.0; " + 
//			"	i2 integer := 1; " + 
//			" begin " + 
//			"	select CASE WHEN max(sd.no) IS NULL THEN 0 ELSE max(sd.no) END into i " + 
//			" 	from programapply pa, satisfaction s, satisfaction_detail sd, program p " + 
//			" 	where pa.seq = s.programapply_seq and pa.program_seq = p.seq and s.seq = sd.satisfaction_seq " + 
//			" 	and s.submit_date is not null and p.seq = n; " + 
//			"	select CASE WHEN count(sd.satisfaction_seq) IS NULL THEN 0 ELSE count(sd.satisfaction_seq)/i END into j " + 
//			" 	from programapply pa, satisfaction s, satisfaction_detail sd, program p " + 
//			" 	where pa.seq = s.programapply_seq and pa.program_seq = p.seq and s.seq = sd.satisfaction_seq " + 
//			" 	and s.submit_date is not null and p.seq = n; " + 
//			"	loop " + 
//			"		select CASE WHEN sum(sd.satisfaction_num) IS NULL THEN 0 ELSE sum(sd.satisfaction_num) END into a " + 
//			" 		from programapply pa, satisfaction s, satisfaction_detail sd, program p " + 
//			" 		where pa.seq = s.programapply_seq and pa.program_seq = p.seq and s.seq = sd.satisfaction_seq " + 
//			" 		and s.submit_date is not null and sd.no = i and p.seq = n; " + 
//			"		total := total + (a / j); " + 
//			"		exit when i2 > i; " + 
//			"		select i2+1 into i2; " + 
//			"	end loop; " + 
//			"	total := total / i; " + 
//			"	return total; " + 
//			" end; " + 
//			" $result$ language plpgsql; " + 
//			" select CASE WHEN totalAvg(seq) IS NULL THEN 0 ELSE totalAvg(seq) END ) " )
	@JsonView(value = ViewModel.DefaultView.class)
	private Double satisfactionTotalPoint;

	// 장학금 신청 가능 여부-총사업비 프로그램 비목중 장학금 항목 등록 & 프로그램 신청상태(접수(5), 진행중(12), 종료(14))
	@Formula(" ( select count(*) > 0 " + " from budgetplandetail bpd, budgetplan bp "
			+ " where bpd.budget_plan_seq=bp.seq " + " and bpd.classification=1 " + " and bp.annual_seq=annual_seq "
			+ " and bp.university_seq=university_seq " + " and bp.course_seq=course_seq "
			+ " and program_status in (5, 12, 14)" + " ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Boolean awardApplicable;
	
	
	/** 활동수기 참여 인원수 . */
	@Formula(" ( select CASE WHEN count(distinct pa.seq) IS NULL THEN 0 ELSE count(distinct pa.seq) END "
			+ " from programapply pa, " 
			+ " programreview pr, "
			+ " program p " 
			+ " where pa.seq = pr.programapply_seq "
			+ " and pa.program_seq=p.seq " 			
			+ " and p.seq=seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer reviewStudentCount;
	
	/** 활동수기 참여 수 . */
	@Formula(" ( select CASE WHEN count(pr.seq) IS NULL THEN 0 ELSE count(pr.seq) END "
			+ " from programapply pa, " 
			+ " programreview pr, "
			+ " program p " 
			+ " where pa.seq = pr.programapply_seq "
			+ " and pa.program_seq=p.seq " 			
			+ " and p.seq=seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer reviewCount;


	@Formula("( SELECT  count(*) from ProgramChange as pc,Program p where pc.program_seq = p.seq and p.seq=seq " +
			" and pc.degree!=1 and pc.change_status=5 )")
	private Integer programChangeCount;


	public Program statusToProgress() {
		this.programStatus = 12;
		return this;
	}

	public void statusToComplete() {
		this.programStatus = 14;
	}

	public boolean checkStatus() {
		return this.programStatus == 5 || this.programStatus == 12;
	}

	public String transFormRecruitDate() {
		return this.recruitStartDate + "~" + recruitEndDate;
	}

	public void toChangeRequest() {

		ChangeStatus changeStatus = ChangeStatus.CHANGE_REQUEST;
		this.changeStatus = changeStatus.getStatus();

	}
	public void toChangeAccept() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_ACCEPT;
		this.changeStatus = changeStatus.getStatus();
		
	}
	public void toChangeReject() {
		
		ChangeStatus changeStatus = ChangeStatus.CHANGE_REJECT;
		this.changeStatus = changeStatus.getStatus();
	}
	
	public void toChangeAllow() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_ALLOW;
		this.changeStatus = changeStatus.getStatus();
	}
	public void toChangeDeny() {
		ChangeStatus changeStatus = ChangeStatus.CHANGE_DENY;
		this.changeStatus = changeStatus.getStatus();
		
	}
	
	public void changeStatusToNull() {
		this.changeStatus = null;
	}
	
	public Integer getChangeStatus() {
		return this.changeStatus;
	}
	
	@JsonIgnore
	public String getProgramChangeStatusName() {
		
		String name ="";
		if (nonNull(this.changeStatus)) {

			switch (this.changeStatus) {
			case 2:
				name = ChangeStatus.CHANGE_REQUEST.getName();
				break;
			case 3:
				name = ChangeStatus.CHANGE_ACCEPT.getName();
				break;
			case 4:
				name = ChangeStatus.CHANGE_REJECT.getName();
				break;
			case 5:
				name= ChangeStatus.CHANGE_ALLOW.getName();
				break;
			case 6:
				name= ChangeStatus.CHANGE_DENY.getName();
				break;
			default:
				break;
			}
		}
		return name;
	}
	
	
	public Map<String, Object> convertToEnumMap() {

		Map<String, Object> maps = null;

		if (nonNull(this.changeStatus)) {

			switch (this.changeStatus) {
			case 2:
				maps = ChangeStatus.CHANGE_REQUEST.getMaps();
				break;
			case 3:
				maps = ChangeStatus.CHANGE_ACCEPT.getMaps();
				break;
			case 4:
				maps = ChangeStatus.CHANGE_REJECT.getMaps();
				break;
			case 5:
				maps = ChangeStatus.CHANGE_ALLOW.getMaps();
				break;
			case 6:
				maps = ChangeStatus.CHANGE_DENY.getMaps();
				break;
			default:
				break;
			}

		}
		return maps;
	}

}
