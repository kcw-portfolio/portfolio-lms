package com.chonnam.clu.satisfaction.dto;

import java.util.Date;
import java.util.List;

import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SatisfactionStatisticsDto {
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
	private Integer programStatus;
	private String programStatusName;
	private Integer memberCount;			//모집정원
	private Integer applyCount;				//프로그램 개설 신청 인원
	private Integer satisfactionCount;		//만족도 작성 인원
	private Integer noSatisfactionCount;		//만족도 미작성 인원
	private Double satisfactionTotalPoint;	//만족도  총점수
	private Double satisfactionAveragePoint;	//만족도 평균점수
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date templateSatisfactionStartDate;	//만족도 조사 기간 시작일
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date templateSatisfactionEndDate;	//만족도 조사 기간 종료일
	private String templateSatisfaction;		//만족도 템플릿 json 데이터
	//private List<SatisfactionStatisticsDetail> satisfactionStatisticsDetails;	//만족도 통계 정보
	private List<SatisfactionStatisticsDetail> satisfactionStatisticsDetails;	//만족도 통계 정보
	private List<SatisfactionStatisticsStudentDetail> satisfactionStatisticsStudentDetails;	//만족도 학생 평균 통계 정보
	

}
