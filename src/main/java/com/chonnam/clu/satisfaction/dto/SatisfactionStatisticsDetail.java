package com.chonnam.clu.satisfaction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SatisfactionStatisticsDetail {
	
	private String name;
	private Long seq;
	private Integer no;
	private String content;
	private Integer numCount;
	private Integer num5;
	private Integer percent5;
	private Integer num4;
	private Integer percent4;
	private Integer num3;
	private Integer percent3;
	private Integer num2;
	private Integer percent2;
	private Integer num1;
	private Integer percent1;
	private Double noAverage;
	
}
