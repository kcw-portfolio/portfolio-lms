package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Date;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramApplyDto implements Serializable {
	
	/**
	 * 
	 */
	
	/** serialVersionUID. */
	private static final long serialVersionUID = 1L;

	private Long seq;  
	private Program program; 
	private Student student;
	private String id;
	private String registrationNo;
	private String name;
	private String nameEn;
	private String studentNo;
	private String phone;
	private String email;
	private Integer military;
	private String militaryName;
    private String zipCode;
	private String address;	
	private String addressDetail;
	private String grade;
	private Integer gender;
	private String genderName;
    private Course course;
    private String courseName;
    private String universityName;
    private Department department;
    private String departmentName;
    private String majorName;
    private CommonCode employment;  
    private String employmentName;
	private String imageHeadShot;
	private String imageSign;
	private String comment;	
	private Integer applyStatus;
	private String applyStatusName;
	private Integer applyKind;
	private String applyKindName;
	private Integer status;
	private String statusName;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date completionDate;	
	private Staff completionStaff;
	private String programApplyHopeProgramList;
	private Boolean satisfactionStatus;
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
