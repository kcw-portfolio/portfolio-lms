package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class StudentDto implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long seq;
	private String id;	
	@JsonIgnore
	private String password;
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
	private AuthLevel level;
	private Long universitySeq;
	private String universityCode;
	private String universityName;
	private Course course;
    private String courseSeq;
    private String courseCode;
    private String courseName;
    private Department department;
	private String departmentName;
	private String majorName;	
    private CommonCode employment;
	private String employmentName;
	private String imageHeadShot;
	private String imageSign;
	private Date agreementDate;
	private Integer agreement;
	private String comment;
	private Integer passwordStatus;
	private String passwordStatusName;
	private Date passwordLastUpdated;
	private Integer certificationStatus;
	private String certificationStatusName;
	@JsonFormat(shape= JsonFormat.Shape.STRING, pattern=JsonFormatUtil.PATTERN, timezone=JsonFormatUtil.TIMEZONE)
	private Date certificationLastUpdated;
	private Staff certificationStaff;		
	private List<StudentHopeProgram> studentHopePrograms = new ArrayList<StudentHopeProgram>();	
	//학생 참여 희망 프로그램 정보 - seq 체크 결과 반환
	private List<CommonCode> studentHopeProgramCodes = new ArrayList<CommonCode>();
	private String studentHopeProgramList;
	private Annual annual;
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
	
		
	@Builder
	public StudentDto( Long seq,
			 String id,	
			 String registrationNo,
			 String name,	
			 String studentNo,	
			 String phone,	
			 String email,
			 String grade,
			 Integer gender,
			 String genderName,
			 Long universitySeq,
			 String universityCode,
			 String universityName,
		     String courseSeq,
		     String courseCode,
		     String courseName,
			 String departmentName,
			 String majorName,	
			 String employmentName,
			 Integer agreement,
			 String comment,
			 Department department
) {
		
			
		this.seq = seq;
		this.id = id;
		this.registrationNo = registrationNo;
		this.name = name;
		this.studentNo = studentNo;
		this.phone = phone;
		this.email = email;
		this.grade = grade;
		this.gender = gender;
		this.genderName = genderName;
		this.universitySeq = universitySeq;
		this.universityCode = universityCode;
		this.universityName = department.getUniversity().getName();
		this.courseSeq = courseSeq;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.majorName = majorName;
		this.agreement = agreement;
		this.comment = comment;	
		this.departmentName = department.getName();
		this.department = department;
	}


	public ProgramChangeVO.StudentVO toVO(){
		return ProgramChangeVO.StudentVO.builder().department(this.department)
				.email(this.email).grade(this.grade).genderName(this.genderName)
				.name(this.name).phone(this.phone).registrationNo(this.registrationNo)
				.seq(this.seq).id(this.id).studnetNo(this.studentNo).universityName(this.universityName).departmentName(departmentName).build();
	}



	
	@Getter
	@NoArgsConstructor(access = AccessLevel.PROTECTED)
	public static class Response {
		
		private String id;
		private String registrationNo;
		private String name;
		private String studentNo;	
		private String phone;
		private String email;
		private String grade;
		private String genderName;
		private String universityName;
		private Department department;
		
		@Builder
		public Response(String id,String registrationNo,String name,String studnetNo,String phone,String email,String grade,String genderName,String universityName,Department department) {
			this.id = id;
			this.registrationNo = registrationNo;
			this.name = name;
			this.studentNo = studnetNo;
			this.phone = phone;
			this.email = email;
			this.grade = grade;
			this.genderName = genderName;
			this.universityName = universityName;
			this.department = department;
		}
	}
	
	
	public StudentDto.Response toResponseModel(){
		
		return Response.builder().id(this.id).registrationNo(this.registrationNo)
				.name(this.name).studnetNo(this.studentNo).phone(this.phone)
				.email(this.email).grade(this.grade).genderName(genderName).universityName(universityName)
				.department(this.department).build();		
	}
	
	public Student toEntity() {
		return new Student(this.getSeq());
	}
	
}
