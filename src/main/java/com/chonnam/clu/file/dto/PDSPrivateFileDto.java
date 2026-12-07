package com.chonnam.clu.file.dto;

import java.io.Serializable;
import java.util.Date;

import com.chonnam.clu.program.models.PDSPrivate;
import com.chonnam.clu.utils.JsonFormatUtil;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PDSPrivateFileDto implements Serializable {
	private Long seq;
	private String key; //uuid
	private String id;	//fileDate+_+key(uuid)
    private String fileName;    
    private String fileExt;    
    private String fileFullPath;
    private String mimeType;
    private String fileDate;
    private String paramName;
    private Integer fileSize;
    private PDSPrivate pDSPrivate;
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
