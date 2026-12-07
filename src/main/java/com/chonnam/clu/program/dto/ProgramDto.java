package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgramDto implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long seq;
	private String id;
	private String name;
	private String nameEn;
	private String title;
	private Integer bodyType;
	private String body;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date recruitStartDate;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date recruitEndDate;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date scheduleStartDate;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date scheduleEndDate;
	private String scheduleDate;
	private String description;
	private String professorName;
	private String place;
	private Integer memberCount;
	private Integer applyCount;
	private Integer changeApplyCount;
	private String memberConditionUniversity;
	private String memberConditionCourse;
	private String memberConditionDepartment;
	private String relationName;
	private CommonCode cooperation;
	private String cooperationName;
	private String etcParticipant;
	private CommonCode programClassification;
	private CommonCode businessProgram;
	private Annual annual;
	private University university;	
	private Course course;
    private String courseCode;
    private String courseName;
    private Department department;    
	private CommonCode programParent;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date applyDate;
	private Staff staff;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date cancelApplyDate;
	private Staff cancelApplyStaff;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date approveDate;
	private Staff approveStaff;
	private String approveDescription;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date cancelApproveDate;
	private Staff cancelApproveStaff;
	private String cancelApproveDescription;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date receiptDate;
	private Integer receiptDateSeq;
	private Staff receiptStaff;
	private String receiptDescription;    
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)    
	private Date cancelReceiptDate;
	private Staff cancelReceiptStaff;
	private String cancelReceiptDescription;	
	private String programCode;
	private Integer programStatus;
	private String programStatusName;
	private String oldProgramCode;  
	private String oldProgramCodePeriod;  		
	private String oldProgramName;
	private Double planBudgetTotalAmount;
	private Boolean active;
    private BudgetPlanDetail budgetPlanDetail;
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)   
    private Date templateSatisfactionStartDate;
    @JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)    
    private Date templateSatisfactionEndDate;
    private String templateSatisfaction;
    private Integer satisfactionCount;
    private Double satisfactionTotalPoint;
    private Boolean awardApplicable;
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
	private Map<String,Object> changeStatusMap;
	private String changeStatusName;
	private Integer changeStatus;
	private Integer reviewStudentCount;
	private Integer reviewCount;
	private Integer programChangeCount;
	 
}
