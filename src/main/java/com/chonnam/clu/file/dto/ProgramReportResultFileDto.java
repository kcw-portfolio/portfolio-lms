package com.chonnam.clu.file.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;

import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.program.models.Program;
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
public class ProgramReportResultFileDto implements Serializable {
	private Long seq;
	private Integer kind;
	private String key; //uuid
	private String id;	//fileDate+_+key(uuid)
    private String fileName;    
    private String fileExt;    
    private String fileFullPath;
    private String mimeType;
    private String fileDate;
    private String paramName;
    private Integer fileSize;
    private Notice notice;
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
