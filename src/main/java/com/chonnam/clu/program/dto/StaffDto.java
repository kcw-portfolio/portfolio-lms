package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Date;

import com.chonnam.clu.program.models.*;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StaffDto implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long seq;
	private String id;	
	@JsonIgnore
	private String password;
	private String name;
	private String nameEn;	
	private String employeeNo;	
	private String phone;	
	private String email;		
	private AuthLevel level;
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
	private String imageSign;
	private Department department;
	private String positionName;
	private String positionCode;
	private String insertedPosition;
	private University university;
	private Course course;
}
