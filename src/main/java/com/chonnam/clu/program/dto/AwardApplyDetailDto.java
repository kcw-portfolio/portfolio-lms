package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Date;

import org.hibernate.annotations.Formula;

import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.chonnam.clu.view.model.ViewModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AwardApplyDetailDto implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long seq;
	private String id;
	private String name;
	private String nameEn;
	private Integer classification;
	private String classificationName;
	private String universityName;
	private String courseName;
	private String departmentName;
	private String studentName;
	private String studentNo;
	private String phone;
	private String email;	
	private String bank;
	private String account;
	private Double amount;
	private AwardApply awardApply;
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
