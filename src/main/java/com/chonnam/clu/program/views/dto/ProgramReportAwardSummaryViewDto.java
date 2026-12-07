package com.chonnam.clu.program.views.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramReportAwardSummaryViewDto implements Serializable {
	
	private Long seq;
	private Long no;
	private Long programSeq;
	private String id;
	private String name;
	private String nameEn;
	private Long annualSeq;
	private String annualName;
	private Long universitySeq;
	private String universityCode;
	private String universityName;	
	private Long courseSeq;
	private String courseCode;
    private String courseName;
//    private Long departmentSeq;
//    private String departmentName;
//    private String departmentKindCode;
//    private String departmentKindName;
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    private Date scheduleStartDate;
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
    private Date scheduleEndDate;
    private String period;
    private String programCode;
    private Integer programStatus;
	private String programStatusName;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date applyDate;
	private Long staffSeq;
	private String staffName;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date approveDate;
	private Long approveStaffSeq;
	private String approveStaffName;
	private String approveDescription;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date receiptDate;
	private Integer receiptDateSeq;
	private String receiptDateSeqString;
	private Long receiptStaffSeq;
	private String receiptStaffName;
	private String receiptDescription;
	private Integer memberCount;
	private Integer totalCount;
	private String relationName;
	private Long cooperationSeq;
	private String cooperationName;
	private Long programClassificationSeq;
	private String programClassificationName;
	private Long businessPogramSeq;
	private String businessProgramName;	
	private Long programBusinessSeq;
	private String programBusinessId;	
	private String programBusinessName;
	private Long programTopSeq;
	private String programTopId;	
	private String programTopName;
	private Long programBottomSeq;
	private String programBottomId;
	private String programBottomName;	
	private String programTopBottomId;
	private String etcParticipant;	
	private String note;
	private Integer useClass;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date inserted;
	private Long insertedId;
	private String insertedIp;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date updated;
	private Long updatedId;
	private String updatedIp;
	private Double totalAmount;
	private Long budgetPlanSeq;
	private Long budgetPlanDetailSeq;
	private Long programBudgetSeq;
	private String programBudgetName;
	private Double programBudgetAmount;
	private Long programReportSeq;
	private Integer reportType;
	private String reportTypeName;
	private Integer degree;	
	private String programContent;
	private Double reportTotalAmount;	
	private Long detailSeq;	
	private Integer detaiNo;
	private String detailName;
	private Integer type;
	private String typeName;
	private String awardApplyOrganization;
	private String awardApplyName;
	private String awardApplyPhone;
	private Integer awardApplyStatus;	
	private String awardApplyStatusName;
	private String awardApplyBusinessTeam;		
	private Double awardApplyTotalAmount;	
//	private Long programPlanBudgetSeq;	
//	private Long programPlanBudgetItemSeq;
//	private String programPlanBudgetName;
//	private Double programPlanBudgetQuantity;
//    private Double programPlanBudgetUnitPrice;
//    private Double programPlanBudgetTimes;
//    private Double programPlanBudgetAmount;
//    private String programPlanBudgetOutput;
	private String awardApplyDetailUniversityName;
	private String awardApplyDetailCourseName;
	private String awardApplyDetailDepartmentName;
	private String awardApplyDetailStudentName;
	private String awardApplyDetailStudentNo;
	private String awardApplyDetailPhone;
	private String awardApplyDetailEmail;
	private String awardApplyDetailBank;
	private String awardApplyDetailAccount;
	private String gub;
	private String gubName;
	private Integer classification;
	private String classificationName;
	private Long budgetSeq;
	private String budgetName;	
	private Double amount;
	private Integer programReviewCount;
	private Integer satisfactionCount;
	private String data;	
	
}
