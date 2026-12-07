package com.chonnam.clu.budget.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetStatisticsDto implements Serializable {
	
	private Long seq;
	private Integer gub;
    private Long annualSeq;    
    private String annualName;    
    private Long universitySeq;
    private String universityId;
    private String universityName;
    private Long courseSeq;
    private String courseId;
    private String courseName;
    private Long programSeq;
	private String programName;
	private String programCode;
	private Integer classification;	   
	private Long programBudgetSeq;
	private String programBudgetName;
	private Double programBudgetAmount;
	private Long programReoprtBudgetSeq;
	private String programReoprtBudgetName;
	private Double amount;
	private Double remain;
	private Double use_rate;

}
