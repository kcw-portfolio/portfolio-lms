package com.chonnam.clu.program.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.chonnam.clu.file.models.ProgramReportFile;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReportCost;
import com.chonnam.clu.program.models.ProgramReportImage;
import com.chonnam.clu.program.models.ReportContent;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgramReportDto implements Serializable {
		
	private Long seq;
	private String id;
	private String name;
	private String nameEn;
	private String submitDate;
	private String sender;
	private String senderGroup;
	private String senderPhone;
	private String senderPosition;
	private ReportType reportType;
	private Integer degree;
	private Integer flag;
	private ReportContent content;
	private Program program;
    private List<ProgramReportCost> programReportCosts = new ArrayList<>();
	private List<ProgramReportImage> images = new ArrayList<>();
    private List<ProgramReportFile> programReportFiles = new ArrayList<ProgramReportFile>();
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
