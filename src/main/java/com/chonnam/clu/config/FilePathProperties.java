package com.chonnam.clu.config;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class FilePathProperties {
	private String forms;
	private String excelTemp;
    private String excelDownload;
    private String fileTemp;
    private String fileUpload;
    private String boardImageFile;
}