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
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.file.models.AwardApplyFile;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 장학금 신청 모델 클래스.
 */
@Builder
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "awardapply")
public class AwardApply extends CustomAuditable<Long> implements Serializable  {

	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** 기본 정렬 순서 대학교이름(오름차순), 트랙시퀀스(오름차순), 프로그램이름(오름차순), seq(내림차순) . */
	@Transient
	public static String DEFAULT_ORDER_STRING = "program.annual.name:desc,program.university.name:asc,program.course.seq:asc,program.name:asc,seq:desc";

	public static String DEFAULT_FILTER = "seq,awardApplyDetails[seq,universityName,courseName],"
			+ "program[seq,name,university[seq,name],course[seq,name],annual[seq,name]]," 
			+ "status,statusName,applyDate,staff[seq,name],approveDate,approveStaff[seq,name],"
			+ "approveDescription,receiptDate,receiptStaff[seq,name],receiptDescription"
			+ "businessTeam,organization,applyName,applyPhone,totalAmount,type,typeName";

	/** 장학금 신청. */
	@Id
	@SequenceGenerator(name = "awardapply_seq", sequenceName = "awardapply_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "awardapply_seq")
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
	
	/** 지원기관. */
	@Column(name = "organization")
	@JsonView(value = ViewModel.DefaultView.class)
	private String organization;
	
	/** 대학/담당자. */
	@Column(name = "apply_name")
	@JsonView(value = ViewModel.DefaultView.class)
	private String applyName;
	
	/** 신청자 연락처. */
	@Column(name = "apply_phone")
	@JsonView(value = ViewModel.DefaultView.class)
	private String applyPhone;
	
	/** 사업단이름. */
	@Formula(" (select s.attribute1 from setting s where s.classification='DB' and s.key='businessteam' ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String businessTeam;
		
	/** 총장학금 신청액. */
	@Formula(" (select sum(aad.amount) from awardapplydetail aad, awardapply aa where aad.awardapply_seq = aa.seq and aa.seq =seq ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private Double totalAmount;
	
	/** 장학금 신청 상태. */
	@Column(name = "status")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer status;
	
	/** 장학금 신청 상태 명칭. */
	//@Transient	
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='p006' and cc.id=status::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String statusName;
	
	/** 프로그램 정보. */
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "program_seq", nullable = true)
	})    
	private Program program;
	
	/** 신청일자. */
	@Column(name = "apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date applyDate;
	
	/** 프로그램 개설(신청)자 정보. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "staff_seq", nullable = true)
	})    
    private Staff staff;
    
    /** 취소신청 일자. */
	@Column(name = "cancel_apply_date")
	@JsonView(value = ViewModel.DefaultView.class)
	private Date cancelApplyDate;

	/** 취소신청자  정보. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "cancel_apply_staff_seq", nullable = true)
	})    
    private Staff cancelApplyStaff;
    
    /** 승인/미승인일자. */
    @Column(name = "approve_date")
    @JsonView(value = ViewModel.DefaultView.class)
    private Date approveDate;
    
	/** 프로그램 승인자/미승인자 정보. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "approve_staff_seq", nullable = true)
	})    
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
	@JoinColumns({
		@JoinColumn(name = "cancel_approve_staff_seq", nullable = true)
	})    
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
	@JoinColumns({
		@JoinColumn(name = "receipt_staff_seq", nullable = true)
	})    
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
	@JoinColumns({
		@JoinColumn(name = "cancel_receipt_staff_seq", nullable = true)
	})    
    private Staff cancelReceiptStaff;
	
	/** 취소신청 접수/반려 내용. */
	@Column(name = "cancel_receipt_description")
	@JsonView(value = ViewModel.DefaultView.class)
	private String cancelReceiptDescription;
	
    
	/** 총사업비 지급신청서 상세 정보. */
    @ManyToOne    
	@JoinColumns({
		@JoinColumn(name = "budgetplandetail_seq", nullable = true)
	})    
    private BudgetPlanDetail budgetPlanDetail;
    
	/** 예산비목. */
    @ManyToOne
	@JoinColumns({
		@JoinColumn(name = "budget_seq", nullable = true)
	})    
    private CommonCode budget;  
    
    
	/** 장학금 신청 타입(0:담당자, 1:관리자). */
	@Column(name = "type")
	@JsonView(value = ViewModel.DefaultView.class)
	private Integer type;

	/** 장학금 신청 타입(0:담당자, 1:관리자) 명칭. */
	@Formula(" (select cc.name from commoncode cc where cc.class_code='1' and cc.middle_code='0014' and cc.id=type::VARCHAR ) ")
	@JsonView(value = ViewModel.DefaultView.class)
	private String typeName;    
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "awardApply")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<AwardApplyDetail> awardApplyDetails = new ArrayList<AwardApplyDetail>();
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "awardApply")
    @JsonIgnore    
    @OrderBy("seq ASC")
    private List<AwardApplyFile> awardApplyFiles = new ArrayList<AwardApplyFile>();
	
}
