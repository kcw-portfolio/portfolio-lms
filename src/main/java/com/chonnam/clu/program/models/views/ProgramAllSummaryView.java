package com.chonnam.clu.program.models.views;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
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
@Table(name = "program_all_summary_view")
public class ProgramAllSummaryView implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;
	//p.annual_seq, p.university_seq, p.course_seq, p.name, y.report_type, y.degree, y.classification, y.budget_name DESC
	@Transient
	public static String DEFAULT_ORDER_STRING = "annualSeq:asc,universitySeq:asc,courseSeq:asc,reportType:asc,degree:asc,classification:asc,budgetName:asc";

	@Transient
	public static String DEFAULT_FILTER = "seq,id,name,nameEn,inserted,updated,useClass";
	
	//프로그램 정보 시작-----------------------------------------------
	/** 프로그램시퀀스. */
	@Id
	@Column(name = "seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long seq;
	
	@Transient
	@JsonView(value = ViewModel.DefaultView.class)
	private Long no;
	
	@Column(name = "program_view_program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programSeq;
	
	/** 아이디. */
	@Column(name = "program_view_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String id;

	/** 한글이름. */
	@Column(name = "program_view_name", nullable=false)
	@JsonView(value = ViewModel.DefaultView.class)
	private String name;

	/** 영문이름. */
	@Column(name = "program_view_name_en")
	@JsonView(value = ViewModel.DefaultView.class)
	private String nameEn;
	
	/** 연차Seq. */
	@Column(name = "program_view_annual_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long annualSeq;
	
	/** 연차이름. */
	@Column(name = "program_view_annual_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String annualName;
	
	/** 대학교Seq. */
	@Column(name = "program_view_university_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long universitySeq;
	
	/** 대학교 코드. */
	@Column(name = "program_view_university_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityCode;
	
	/** 대학교 이름. */
	@Column(name = "program_view_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String universityName;	
	
	@Column(name = "program_view_course_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long courseSeq;
	
	@Column(name = "program_view_course_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private String courseCode;
	
	@Column(name = "program_view_course_name")
	@JsonView(value = ViewModel.DefaultView.class)
    private String courseName;
	
//	@Column(name = "program_view_department_seq")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private Long departmentSeq;
	
//	@Column(name = "program_view_department_kind_code")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private String departmentKindCode;
	
//	@Column(name = "program_view_department_kind_name")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private String departmentKindName;
	
//	@Column(name = "program_view_department_name")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private String departmentName;
	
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
	
	/** 프로그램기간. */
	@Column(name = "program_period")
	@JsonView(value = ViewModel.DefaultView.class)
	private String period;
	
	@Column(name = "program_view_program_code")
	@JsonView(value = ViewModel.DefaultView.class)
    private String programCode;
	
	/** 프로그램상태. */
	@Column(name = "program_view_program_status_code")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer programStatus;
	
//	/** 프로그램상태 명칭. */
	@Column(name = "program_view_program_status_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programStatusName;
	
	/** 신청일자. */
	@Column(name = "program_view_apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date applyDate;
	
	/** 신청자 seq. */
	@Column(name = "program_view_staff_seq")
	@JsonView(value = ViewModel.DefaultView.class)
    private Long staffSeq;
	
	/** 신청자 이름. */
	@Column(name = "program_view_staff_name")
	@JsonView(value = ViewModel.DefaultView.class)
    private String staffName;
	
	/** 승인/미승인일자. */
	@Column(name = "program_view_aprove_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date approveDate;
	
	/** 승인자/미승인자 seq. */
	@Column(name = "program_view_approve_staff_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long approveStaffSeq;
	
	/** 승인자/미승인자 이름. */
	@Column(name = "program_view_approve_staff_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String approveStaffName;
	
	/** 승인/미승인 내용. */
	@Column(name = "program_view_approve_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String approveDescription;
		
	/** 접수/반려일자. */
	@Column(name = "program_view_receipt_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date receiptDate;
	
	/** 접수일자별 순서. */
	@Column(name = "program_view_receipt_date_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer receiptDateSeq;
	
	/** 접수일자(yymmdd)+순(xxx). */
	@Column(name = "program_view_receipt_date_seq_string")
	@JsonView(value = ViewModel.DefaultView.class)
	private String receiptDateSeqString;		
	
	/** 프로그램 접수자/반려자 seq. */
	@Column(name = "program_view_receipt_staff_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long receiptStaffSeq;
	
	/** 프로그램 접수자/반려자 이름. */
	@Column(name = "program_view_receipt_staff_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String receiptStaffName;
	
	/** 접수/반려 내용. */
	@Column(name = "program_view_receipt_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String receiptDescription;	
	
	/** 모집정원. */
	@Column(name = "member_count")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer memberCount;
	
	/** 프로그램 개설 신청 인원 or 장학금 신청 인원. */
	@Column(name = "total_count")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer totalCount;
	
	/** 연계 공공기관 및 산업체. */
	@Column(name = "relation_name", length=255)
	@JsonView(value = ViewModel.DefaultView.class)
	private String relationName;
	
	/** 산업체 협력 내용-통합코드Seq. */
	@Column(name = "program_cooperation_seq", length=255)
	@JsonView(value = ViewModel.DefaultView.class)
	private Long cooperationSeq;
	
	/** 산업체 협력 내용. */
	@Column(name = "cooperation_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String cooperationName;
	
	/** 프로그램 분류-통합코드Seq. */
	@Column(name = "program_classification_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programClassificationSeq;
	
	/** 프로그램 분류 명칭. */
	@Column(name = "program_classification_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programClassificationName;
	
	/** 사업계획반영 프로그렘 총괄 분류-통합코드Seq. */
	@Column(name = "business_program_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long businessProgramSeq;
	
	/** 프로그램 분류 명칭. */
	@Column(name = "business_program_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessProgramName;
	
	/** 사업이름 -통합코드Seq. */
	@Column(name = "program_business_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programBusinessSeq;
		
	/** 사업이름 코드. */
	@Column(name = "program_business_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programBusinessId;	
	
	/** 사업이름 명칭. */
	@Column(name = "program_business_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programBusinessName;	
	
	/** 프로그램(상)-통합코드Seq. */
	@Column(name = "program_top_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programTopSeq;
		
	/** 프로그램(상) 코드. */
	@Column(name = "program_top_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programTopId;	
	
	/** 프로그램(상) 명칭. */
	@Column(name = "program_top_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programTopName;	
	
	/** 프로그램(하)-통합코드Seq. */
	@Column(name = "program_bottom_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programBottomSeq;
		
	/** 프로그램(하) 코드. */
	@Column(name = "program_bottom_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programBottomId;	
	
	/** 프로그램(하) 명칭. */
	@Column(name = "program_bottom_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programBottomName;	
	
	/** 프로그램(상+하) 코드. */
	@Column(name = "program_tom_and_bottom_id")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programTopBottomId;		
	
	/** 기타참가자. */
	@Column(name = "etc_participant")
	@JsonView(value = ViewModel.DefaultView.class)
	private String etcParticipant;
    
	@JsonView(value = ViewModel.DefaultView.class)
	@Column(name="program_view_note")
	private String note;
	
	@Column(name = "program_view_use_class")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer useClass;
    	
    @Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    @Column(name="program_view_inserted", columnDefinition = "TIMESTAMP WITHOUT TIME ZONE default (now() at time zone 'Asia/Seoul')")
    private Date inserted;

    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="program_view_inserted_id")
    private Long insertedId;
    
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name="program_view_inserted_ip")
    private String insertedIp;

    @Temporal(TemporalType.TIMESTAMP)
	@JsonView(value = ViewModel.DefaultView.class)
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    @Column(name="program_view_updated", columnDefinition="TIMESTAMP DEFAULT NULL")
    private Date updated;

    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name = "program_view_updated_id")
    private Long updatedId;
    
    @JsonView(value = ViewModel.DefaultView.class)
    @Column(name = "program_view_updated_ip")
    private String updatedIp;
    //프로그램 정보 끝-----------------------------------------------
	
	//신청금액
	@Column(name = "total_amount")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double totalAmount;
	
	//총사업지 지급 신청서 정보 시작-----------------------------------------------
	/** 총사업비 지급 신청서 Seq. */
	@Column(name = "budget_plan_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long budgetPlanSeq;
	//총사업지 지급 신청서 정보 끝-----------------------------------------------
	
	//총사업지 지급 신청서 상세 정보 시작-----------------------------------------------
	/** 총사업비 지급 신청서 상세 Seq. */
	@Column(name = "budgetplandetail_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long budgetPlanDetailSeq;
	
	/** 프로그램 비목 Seq. */
	@Column(name = "program_budget_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programBudgetSeq;
	
	/** 프로그램 비목 명칭. */
	@Column(name = "program_budget_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programBudgetName;
		
	/** 프로그램 비목 예산액. */
	@Column(name = "program_budget_amount")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double programBudgetAmount;
	//총사업지 지급 신청서 상세 정보 끝-----------------------------------------------
	
	//프로그램 보고서 정보 시작-----------------------------------------------
	/** 보고서 Seq. */
	@Column(name = "program_report_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long programReportSeq;
	
	/** 보고서 종류(0 : 중간보고서, 1: 최종보고서). */
	@Column(name = "report_type")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer reportType;
	
	/** 내용(중간보고서, 최종보고서,장학금). */
	@Column(name = "report_type_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String reportTypeName;
		
	/** 보고서 차수. */
	@Column(name = "degree")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer degree;	
	
	/** 보고서 프로그램 결과 및 요약. */
	@Column(name = "program_content")
	@JsonView(value = ViewModel.DefaultView.class)
	private String programContent;	
	
	/** 프로그램별 사용 합계 금액(사용액). */
	//@Formula(" (select sum(prc.amount * 1000) from programreportcost prc where prc.programreport_seq =program_report_seq ) ")
	//@Formula(" (select sum(prc.amount) from programreportcost prc where prc.programreport_seq =program_report_seq ) ")
	@Formula(" (select sum(prc.amount) "
			+ " from programreportcost prc, programreport pr "
			+ " where prc.programreport_seq = pr.seq  "
			+ " and pr.program_seq =program_view_program_seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double reportTotalAmount;
	
	//프로그램 보고서 정보 끝-----------------------------------------------
	
	//장학금 신청서 내역 시작-----------------------------------------------
	/** 장학금신청서 seq. */
	@Column(name = "detail_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long detailSeq;	
	
	/** 장학금신청서별 내부 번호. */
	@Column(name = "detail_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer detaiNo;
	
	/** 장학금신청서 이름. */
	@Column(name = "detail_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String detailName;
	
	/** 장학금 타입 코드. */
	@Column(name = "detail_type")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer type;
	
	/** 장학금 타입 명칭. */
	@Column(name = "detail_type_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String typeName;
	
	/** 지원기관. */
	@Column(name = "award_apply_organization")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyOrganization;
	
	/** 신청자. */
	@Column(name = "award_apply_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyName;
	
	/** 신청자 연락처. */
	@Column(name = "award_apply_phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyPhone;
	
	/** 장학금 신청 상태. */
	@Column(name = "award_apply_status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer awardApplyStatus;
	
	/** 장학금 신청 상태 명칭. */
	@Column(name = "award_apply_status_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyStatusName;
	
	/** 사업단이름. */
	@Formula(" (select s.attribute1 from setting s where s.classification='DB' and s.key='businessteam' ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyBusinessTeam;
		
	/** 총장학금 신청액(사용액). */
	//장학금 신청서별 합계금액
	//@Formula(" (select sum(aad.amount) from awardapplydetail aad, awardapply aa where aad.awardapply_seq = aa.seq and aa.status = 5 and aa.seq =detail_seq ) ")
	//장학금 프로그램별 합계 금액
	@Formula(" (select sum(aad.amount) from awardapplydetail aad, awardapply aa "
			+ " where aad.awardapply_seq = aa.seq "
			+ " and aa.status = 5 and aa.program_seq =program_view_program_seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double awardApplyTotalAmount;	
	//장학금 신청서 내역 끝-----------------------------------------------
		
	//프로그램 계획 소요예산 내역 시작-----------------------------------------------
	
//    /** 소요예산 seq. */
//	@Column(name = "program_plan_budget_seq")
//	@JsonView(value = ViewModel.DefaultView.class)
//	private Long programPlanBudgetSeq;	
//	
//	/** 예산비목 코드. */
//	@Column(name = "program_plan_budget_item_seq")
//	@JsonView(value = ViewModel.DefaultView.class)
//	private Long programPlanBudgetItemSeq;
//	
//	/** 예산비목 이름. */
//	@Column(name = "program_plan_budget_name")
//	@JsonView(value = ViewModel.DefaultView.class)
//	private String programPlanBudgetName;
//	
//	/** 수량. */
//    @Column(name = "program_plan_budget_quantity")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private Double programPlanBudgetQuantity;
//    
//    /** 단가. */
//    @Column(name = "program_plan_budget_unit_price")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private Double programPlanBudgetUnitPrice;
//    
//    /** 횟수. */
//    @Column(name = "program_plan_budget_times")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private Double programPlanBudgetTimes;
//    
//    /** 금액. */
//    @Column(name = "program_plan_budget_amount")
//	@JsonView(value = ViewModel.DefaultView.class)
//    private Double programPlanBudgetAmount;
//    
//	/** 산출내역 (단가 * 수량 * 횟수 = 금액). */
//	@Column(name = "program_plan_budget_output")
//	@JsonView(value = ViewModel.DefaultView.class)
//	private String programPlanBudgetOutput;	
	//프로그램 계획 소요예산 내역 끝-----------------------------------------------
	
	//장학금 신청서 상세 내역 시작-----------------------------------------------			
	/** 대학교이름. */
	@Column(name = "award_apply_detail_university_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailUniversityName;	
	
	/** 트랙 이름. */
	@Column(name = "award_apply_detail_course_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailCourseName;
	
	/** 학부/학과 이름. */
	@Column(name = "award_apply_detail_department_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailDepartmentName;
	
	/** 학생 이름. */
	@Column(name = "award_apply_detail_student_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailStudentName;
	
	/** 학번. */
	@Column(name = "award_apply_detail_student_no")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailStudentNo;	
	
	/** 전화번호. */
	@Column(name = "award_apply_detail_phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailPhone;	
	
	/** 이메일. */
	@Column(name = "award_apply_detail_email")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailEmail;	
	
	/** 은행이름. */
	@Column(name = "award_apply_detail_bank")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailBank;
	
	/** 계좌번호. */
	@Column(name = "award_apply_detail_account")
	@JsonView(value = ViewModel.DefaultView.class)
	private String awardApplyDetailAccount;
	//장학금 신청서 상세 내역 끝-----------------------------------------------
	
	//지출내역(보고서) 및 장학금 공통항목 시작-----------------------------------------------
	//
	/** 프로그램/장학금 구분 코드(program or award). */
	@Column(name = "gub")
	@JsonView(value = ViewModel.DefaultView.class)
	private String gub;
	
	/** 프로그램/장학금 구분 명칭(장학금 or award). */
	@Column(name = "gub_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String gubName;

	/** 구분 코드. */
	@Column(name = "classification")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer classification;
	
	/** 구분 명칭. */
	@Column(name = "classification_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String classificationName;
	
	/** 예산 비목 Seq. */
	@Column(name = "budget_seq")
	@JsonView(value = ViewModel.DefaultView.class)
	private Long budgetSeq;
	
	/** 예산 비목 명칭. */
	@Column(name = "budget_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String budgetName;	

	/** 예산 비목 사용액. */
	@Column(name = "amount")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double amount;
	//지출내역(보고서) 및 장학금 공통항목 끝-----------------------------------------------
	
	/** 활동수기 참여 인원. */
	@Formula(" ( select count(pa.student_seq) "
			+ " from programreview pr, programapply pa, program p "
			+ " where pr.programapply_seq=pa.seq "
			+ " and pa.program_seq=p.seq "
			+ " and p.seq=program_view_program_seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer programReviewCount;	
	
	/** 만족도 참여 인원. */
	@Formula(" ( select CASE WHEN count(*) IS NULL THEN 0 ELSE count(*) END "
			+ " from programapply pa, satisfaction s, program p "
			+ " where pa.seq = s.programapply_seq "			
			+ " and pa.program_seq=p.seq "
			+ " and s.submit_date is not null "
			+ " and p.seq=program_view_program_seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer satisfactionCount;
	
	/** 자료?. */
	@Column(name = "program_view_data")
	@JsonView(value = ViewModel.DefaultView.class)
	private String data;	
}
