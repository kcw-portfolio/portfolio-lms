package com.chonnam.clu.excel.upload.services;

import java.io.File;

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;

public interface ExcelService {
	public void excelUpload(File destFile);
}
