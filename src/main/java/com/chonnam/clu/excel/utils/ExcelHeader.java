package com.chonnam.clu.excel.utils;


import com.chonnam.clu.program.dto.ProgramReportView;
import com.chonnam.clu.program.models.Program;
import lombok.Getter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Getter
public class ExcelHeader {


    private List<String> headers;

    public ExcelHeader(List<String> headers){
        this.headers = headers;
    }

    public void writeHeader(XSSFWorkbook workbook,XSSFSheet sheet,XSSFRow row,XSSFCell cell){

        for (int i = 0; i < headers.size(); i++) {
            cell = row.createCell(i);
            cell.setCellValue(headers.get(i));
        }

    }

}
