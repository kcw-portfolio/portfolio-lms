package com.chonnam.clu.excel.upload.dto;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentUploadLogDto implements Serializable {
	
	private Long seq;
	private Long studentUploadSeq;
	private String originalSeq;
	private Long universitySeq;
	private String universityCode;
	private String universityName;
	private Long courseSeq;
	private String courseCode;	
	private String courseName;
	private Long dpartmentSeq;
	private String dpartmentName;
	private String majorName;
	private String id;
	private String password;
	private String name;
	private String nameEn;
	private String grade;
	private String studentNo;
	private String phone;
	private String email;
	private String registrationNo;
	private Integer gender;
	private String genderName;
	private Integer military;
	private String militaryName;
	private Integer passwordStatus;
	private Date passwordLastUpdated;
	private Integer certificationStatus;
	private Date certificationLastUpdated;
	private Long programCount;
	private Long annualSeq;
	private Integer errorCode;
	private String errorMessage;
}
