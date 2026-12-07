package com.chonnam.clu.excel.utils;


import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.chonnam.clu.excel.inf.Writer;
import com.chonnam.clu.program.dto.ProgramReportView;
import static java.util.Objects.isNull;
import lombok.Getter;

@Getter
public class StreamingWriter extends Writer<ProgramReportView> {

    private ExcelHeader excelHeader;
    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private XSSFRow row;
    private XSSFCell cell;
    private static String Hypen = "-";

    
    
    public StreamingWriter(ExcelHeader excelHeader){
        this.excelHeader = excelHeader;
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet();
        row = sheet.createRow(0);
        createHeader();
    }


    protected void createHeader(){
        excelHeader.writeHeader(workbook,sheet,row,cell);
    }


    @Override
    public void write(List<ProgramReportView> reportViews) {

    	writeBeforNullCheck(reportViews);
        ProgramReportView vo =null;
        
        for(int i=0; i<reportViews.size(); i++){

            vo = reportViews.get(i);

            row = sheet.createRow(i+1);

            cell = row.createCell(0);
            cell.setCellValue(vo.getType());

            cell = row.createCell(1);
            cell.setCellValue(vo.getProgramName());

            cell = row.createCell(2);
            cell.setCellValue(vo.getCode());

          
            cell = row.createCell(3);
            cell.setCellValue("최종 보고서");

            cell = row.createCell(4);
            cell.setCellValue(vo.getPeriod());

            cell = row.createCell(5);
            cell.setCellValue(vo.getSender());

            cell = row.createCell(6);
            cell.setCellValue(vo.getPhone());

            cell = row.createCell(7);
            cell.setCellValue(vo.getSubmitDate());

        }

    }
    
    public void writeBeforNullCheck(List<ProgramReportView> reportViews) {
    	
    	for(ProgramReportView vo:reportViews) {
    		
    		if(isNull(vo.getDegree()))
    			vo.setDegree(Hypen);
    		
    		if(isNull(vo.getType()))
    			vo.setType(Hypen);
    		
    		if(isNull(vo.getProgramName()))
    			vo.setProgramName(Hypen);
    		
    		if(isNull(vo.getPeriod()))
    			vo.setPeriod(Hypen);
    		
    		if(isNull(vo.getCode()))
    			vo.setCode(Hypen);
    			
    		
    		if(isNull(vo.getPhone()))
    			vo.setPhone(Hypen);
    		
    		if(isNull(vo.getSubmitDate()))
    			vo.setSubmitDate(Hypen);
    		
    		if(isNull(vo.getSender()))
    			vo.setSender(Hypen);

    	}
    
    	    	
    }
    
}
