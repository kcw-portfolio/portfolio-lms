package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.Date;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgramApplyHopeProgramDto implements Serializable {

	private Long seq;
	private ProgramApply programApply;
	private CommonCode programApplyHopeProgram;
	private Integer value;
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
