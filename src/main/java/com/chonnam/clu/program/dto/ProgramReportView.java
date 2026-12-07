package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import com.chonnam.clu.excel.utils.ExcelTarget;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.*;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class ProgramReportView extends ExcelTarget {


	private	Long seq;
	private String type;
	private String programName;
	private String code;
	private String degree;
	private String period;
	private String sender;
	private String phone;
	private String submitDate;

	@JsonIgnore
	public static String[] reportsHeader = {"분류","프로그램명","코드","보고서 차수","운영기간","담당자","담당자 연락처","제출일"};

	@Builder
	public ProgramReportView(Long seq,String type,String programName,String degree,String period,String sender,String phone,String submitDate){

		this.seq = seq;
		this.type = type;
		this.programName = programName;
		this.degree  = degree;
		this.period = period;
		this.sender = sender;
		this.phone = phone;
		this.submitDate = submitDate;
	}

	public static List<String> excelHeaders(){
		return Arrays.asList(reportsHeader);
	}

}
