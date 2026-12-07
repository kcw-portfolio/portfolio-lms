package com.chonnam.clu.program.dto;


import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chonnam.clu.file.models.PDSPrivateFile;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.*;

import javax.persistence.Entity;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PDSPrivateDto implements Serializable {
	
	private Long seq;
	private String id;	
	private String name;
	private String nameEn;
	private String title;
	private Integer bodyType;
	private String body;
	private String writer;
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
	private List<PDSPrivateFile> pDSPrivateFiles;
}
