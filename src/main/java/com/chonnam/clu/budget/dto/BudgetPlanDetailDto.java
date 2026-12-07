package com.chonnam.clu.budget.dto;

import java.io.Serializable;
import java.util.Date;

import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetPlanDetailDto implements Serializable {
	
	private Long seq;
	private BudgetPlan budgetPlan;
	private CommonCode programBudget;
	private Double budgetAmount;
	private Double budgetRemain;	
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
}
