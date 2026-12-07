package com.chonnam.clu.excel.download.views;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.chonnam.clu.excel.component.ExcelWriter;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.models.Student;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.List;
import java.util.Map;

@Component
public class ExcelXlsxView extends AbstractXlsxView {

	
	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) {
		new ExcelWriter(workbook, model, request, response).create();
	}
	
	/*
	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// change the file name
	    response.setHeader("Content-Disposition", "attachment; filename=\"my-xls-file.xls\"");

	    @SuppressWarnings("unchecked")
	    List<StudentDto> studentDtoList = (List<StudentDto>) model.get("users");

	    // create excel xls sheet
	    Sheet sheet = workbook.createSheet("User Detail");
	    sheet.setDefaultColumnWidth(30);

	    // create style for header cells
	    CellStyle style = workbook.createCellStyle();
	    Font font = workbook.createFont();
	    font.setFontName("Arial");
	    //style.setFillForegroundColor(HSSFColor);
	    style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	    font.setBold(true);
	    //font.setColor(HSSFColor.WHITE.index);
	    style.setFont(font);


	    // create header row
	    Row header = sheet.createRow(0);
	    header.createCell(0).setCellValue("Firstname");
	    header.getCell(0).setCellStyle(style);
	    header.createCell(1).setCellValue("LastName");
	    header.getCell(1).setCellStyle(style);
	    header.createCell(2).setCellValue("Age");
	    header.getCell(2).setCellStyle(style);
	    header.createCell(3).setCellValue("Job Title");
	    header.getCell(3).setCellStyle(style);
	    header.createCell(4).setCellValue("Company");
	    header.getCell(4).setCellStyle(style);
	    header.createCell(5).setCellValue("Address");
	    header.getCell(5).setCellStyle(style);
	    header.createCell(6).setCellValue("City");
	    header.getCell(6).setCellStyle(style);
	    header.createCell(7).setCellValue("Country");
	    header.getCell(7).setCellStyle(style);
	    header.createCell(8).setCellValue("Phone Number");
	    header.getCell(8).setCellStyle(style);

	    int rowCount = 1;

	    for(StudentDto dto : studentDtoList){
	        Row studentRow =  sheet.createRow(rowCount++);
	        studentRow.createCell(0).setCellValue(dto.getId());
	        studentRow.createCell(1).setCellValue(dto.getName());
	        studentRow.createCell(2).setCellValue(dto.getPhone());
	        studentRow.createCell(3).setCellValue(dto.getGrade());
	        studentRow.createCell(4).setCellValue(dto.getAddress());
	        studentRow.createCell(5).setCellValue(dto.getAddressDetail());
	        studentRow.createCell(6).setCellValue(dto.getEmail());
	        studentRow.createCell(7).setCellValue(dto.getAgreement());
	        studentRow.createCell(8).setCellValue(dto.getMajorName());
	    }		
	}
	*/
}