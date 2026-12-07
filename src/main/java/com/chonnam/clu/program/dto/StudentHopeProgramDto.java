package com.chonnam.clu.program.dto;

import java.io.Serializable;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Student;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentHopeProgramDto implements Serializable {

	private Long seq;
	private Student student;
	private CommonCode hopeProgram;
	private Integer value;

}
