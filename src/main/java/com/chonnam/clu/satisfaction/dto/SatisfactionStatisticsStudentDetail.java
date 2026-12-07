package com.chonnam.clu.satisfaction.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SatisfactionStatisticsStudentDetail {
	
	private String name;
	private Long seq;
	private Long studentSeq;
	private String studnetId;
	private String studnetName;
	//private Date submitDate;	
	private String submitDate;
	private Integer count;
	private Integer sum;	
	private Double average;
	
}
