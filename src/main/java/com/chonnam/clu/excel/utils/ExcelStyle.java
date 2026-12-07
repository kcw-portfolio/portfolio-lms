package com.chonnam.clu.excel.utils;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.HSSFColor.HSSFColorPredefined;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.IndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.chonnam.clu.utils.ColorUtils;

public class ExcelStyle {

	private static final Logger LOG = LogManager.getLogger(ExcelStyle.class);

	// 스타일 종류
	public static final int DEFAULT = 0;
	public static final int BUDGET = 1;
	
	// Summary 타입
	public static final int COURSE = 3;
	public static final int UNIVERSITY = 5;
	public static final int ANNUAL = 7;
	public static final int TOTAL = 9;

	// 내용 수직 정렬
	public static final int DATA_TYPE_STRING = 0;			//문자열 표시
	public static final int DATA_TYPE_LONG = 1;				//정수형 표시(콤마없음)
	public static final int DATA_TYPE_CURRENCY = 2;			//콤마 표시
	public static final int DATA_TYPE_CURRENCY_POINT_1 = 3;	//콤마표시 + 소수점 1자리 표시
	public static final int DATA_TYPE_CURRENCY_POINT_2 = 4;	//콤마표시 + 소수점 2자리 표시
	public static final int DATA_TYPE_POINT_1 = 5;		//소수점 1자리 표시
	public static final int DATA_TYPE_POINT_2 = 6;		//소수점 2자리 표시
		
	// 내용 수평 정렬
	public static final int ALIGN_LEFT = 0;
	public static final int ALIGN_CENTER = 1;
	public static final int ALIGN_RIGHT = 2;

	// 내용 수직 정렬
	public static final int VALIGN_TOP = 0;
	public static final int VALIGN_MIDDLE = 1;
	public static final int VALIGN_BOTTOM = 2;

	public static XSSFSheet getSheetDefaultStyle(XSSFSheet sheet, boolean merge) {
		// 열 사이즈 자동 설정
		for (int x = 0; x < sheet.getRow(0).getLastCellNum(); x++) {
			sheet.autoSizeColumn(x, merge);
			double colWidth = sheet.getColumnWidth(x) * 1.7;
			sheet.setColumnWidth(x, colWidth < 3000 ? 3000 : (int) colWidth);
		}
		return sheet;
	}

	// 헤더 스타일(cellType : 스타일 종류, alignment : 기본 정렬 값)
	public static CellStyle getHeaderStyle(XSSFWorkbook workbook, Integer cellType, Integer alignment,
			Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		switch (cellType) {
		case DEFAULT:
			templateStyle = getHeaderDefatultStyle(workbook, alignment, vAlignment);
			break;
		case BUDGET:
			templateStyle = getHeaderBudgetStyle(workbook, alignment, vAlignment);
			break;

		default:
			break;
		}

		return templateStyle;
	}

	// 바디 스타일(cellType : 스타일 종류, alignment : 기본 정렬 값)
	public static CellStyle getBodyStyle(XSSFWorkbook workbook, Integer cellType, Integer dataType, Integer alignment,
			Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		switch (cellType) {
		case DEFAULT:
			templateStyle = getBodyDefatultStyle(workbook, dataType, alignment, vAlignment);
			break;
		case BUDGET:
			templateStyle = getBodyBudgetStyle(workbook, dataType, alignment, vAlignment);
			break;

		default:
			break;
		}

		return templateStyle;
	}

	
	// 바디 스타일(cellType : 스타일 종류, alignment : 기본 정렬 값)
	public static CellStyle getSumBodyStyle(XSSFWorkbook workbook, Integer cellType, Integer sumType , Integer dataType, Integer alignment,
			Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		switch (cellType) {
		case DEFAULT:
			templateStyle = getSumBodyDefatultStyle(workbook, sumType, dataType, alignment, vAlignment);
			break;
		case BUDGET:
			templateStyle = getSumBodyBudgetStyle(workbook, sumType, dataType, alignment, vAlignment);
			break;

		default:
			break;
		}

		return templateStyle;
	}
	
	// 기본 타이틀 스타일
	public static CellStyle getHeaderDefatultStyle(XSSFWorkbook workbook, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		// 가는 경계선을 가집니다.
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		// 배경색은 노란색입니다.
		templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
		templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		// 데이터 수평 정렬.
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}
		return templateStyle;
	}

	// 예산내역 타이틀 스타일
	public static CellStyle getHeaderBudgetStyle(XSSFWorkbook workbook, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		// 가는 경계선을 가집니다.
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		// 배경색 grey25%입니다.
		templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
		templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		// 데이터 정렬.
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 기본 내용 스타일
	public static CellStyle getBodyDefatultStyle(XSSFWorkbook workbook, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = (XSSFDataFormat) workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}
		return templateStyle;
	}

	// 기본 내용 스타일
	public static CellStyle getSumBodyDefatultStyle(XSSFWorkbook workbook, Integer sumType, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = (XSSFDataFormat) workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		
		switch (sumType) {
		//트랙소계
		case COURSE:	
			// 배경색 grey25%입니다.
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;

		//대학 소계
		case UNIVERSITY:
			// 배경색 grey25%입니다.
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
		
		//연차소계
		case ANNUAL:
			// 배경색 grey25%입니다.
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
			
		//총합계
		case TOTAL:
			// 배경색 grey25%입니다.
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
			
		
		default:
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
		}
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}
		return templateStyle;
	}

	// 예산내역 내용 스타일
	public static CellStyle getBodyBudgetStyle(XSSFWorkbook workbook, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			//templateStyle.setDataFormat(df.getFormat("#,##0"));
			// templateStyle.setDataFormat((short)8); //8 = "($#,##0.00_);[Red]($#,##0.00)
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 예산내역 내용 스타일
	public static CellStyle getSumBodyBudgetStyle(XSSFWorkbook workbook, Integer sumType, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		HSSFColor color = null;
		switch (sumType) {
		//트랙소계
		case COURSE:	
			// 배경색 grey25%
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());			
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;

		//대학 소계
		case UNIVERSITY:
			
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
		
		//연차소계
		case ANNUAL:
			// 배경색 grey25%
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
			
		//총합계
		case TOTAL:
			// 배경색 grey25%
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());			
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
			
		
		default:
			templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
			templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			break;
		}
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			//templateStyle.setDataFormat(df.getFormat("#,##0"));
			// templateStyle.setDataFormat((short)8); //8 = "($#,##0.00_);[Red]($#,##0.00)
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 헤더 스타일(cellType : 스타일 종류, alignment : 기본 정렬 값)
	public static CellStyle getHeaderStyle(SXSSFWorkbook workbook, Integer cellType, Integer alignment,
			Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		switch (cellType) {
		case DEFAULT:
			templateStyle = getHeaderDefatultStyle(workbook, alignment, vAlignment);
			break;
		case BUDGET:
			templateStyle = getHeaderBudgetStyle(workbook, alignment, vAlignment);
			break;

		default:
			break;
		}

		return templateStyle;
	}

	// 바디 스타일(cellType : 스타일 종류, alignment : 기본 정렬 값)
	public static CellStyle getBodyStyle(SXSSFWorkbook workbook, Integer cellType, Integer dataType, Integer alignment,
			Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		switch (cellType) {
		case DEFAULT:
			templateStyle = getBodyDefatultStyle(workbook, dataType, alignment, vAlignment);
			break;
		case BUDGET:
			templateStyle = getBodyBudgetStyle(workbook, dataType, alignment, vAlignment);
			break;

		default:
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 기본 타이틀 스타일
	public static CellStyle getHeaderDefatultStyle(SXSSFWorkbook workbook, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		// 가는 경계선을 가집니다.
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		// 배경색은 노란색입니다.
		templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
		templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		// 데이터 정렬.
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 예산내역 타이틀 스타일
	public static CellStyle getHeaderBudgetStyle(SXSSFWorkbook workbook, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();

		// 가는 경계선을 가집니다.
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		// 배경색은 노란색입니다.
		templateStyle.setFillForegroundColor(HSSFColorPredefined.GREY_25_PERCENT.getIndex());
		templateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		// 데이터 정렬.
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 기본 내용 스타일
	public static CellStyle getBodyDefatultStyle(SXSSFWorkbook workbook, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = (XSSFDataFormat) workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			//templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}

	// 예산내역 내용 스타일
	public static CellStyle getBodyBudgetStyle(SXSSFWorkbook workbook, Integer dataType, Integer alignment, Integer vAlignment) {
		CellStyle templateStyle = workbook.createCellStyle();
		XSSFDataFormat df = (XSSFDataFormat) workbook.createDataFormat();
		templateStyle.setBorderTop(BorderStyle.THIN);
		templateStyle.setBorderBottom(BorderStyle.THIN);
		templateStyle.setBorderLeft(BorderStyle.THIN);
		templateStyle.setBorderRight(BorderStyle.THIN);
		
		switch (dataType) {
		//문자열 표시
		case DATA_TYPE_STRING:			
			break;
			
		//정수형 표시(콤마없음)
		case DATA_TYPE_LONG:			
			break;

		//콤마 표시
		case DATA_TYPE_CURRENCY:
			templateStyle.setDataFormat(df.getFormat("#,##0"));
			break;
		
		//콤마표시 + 소수점 1자리 표시
		case DATA_TYPE_CURRENCY_POINT_1:
			templateStyle.setDataFormat(df.getFormat("#,##0.0"));
			break;
			
		//콤마표시 + 소수점 2자리 표시
		case DATA_TYPE_CURRENCY_POINT_2:
			templateStyle.setDataFormat(df.getFormat("#,##0.00"));
			break;
			
		//소수점 1자리 표시
		case DATA_TYPE_POINT_1:
			templateStyle.setDataFormat(df.getFormat("0.0"));
			break;
			
		//소수점 2자리 표시
		case DATA_TYPE_POINT_2:
			templateStyle.setDataFormat(df.getFormat("0.00"));
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}
		
		switch (alignment) {
		case ALIGN_LEFT:
			templateStyle.setAlignment(HorizontalAlignment.LEFT);
			break;

		case ALIGN_CENTER:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;

		case ALIGN_RIGHT:
			templateStyle.setAlignment(HorizontalAlignment.RIGHT);
			//templateStyle.setDataFormat(df.getFormat("#,##0"));
			// templateStyle.setDataFormat((short)8); //8 = "($#,##0.00_);[Red]($#,##0.00)
			break;

		default:
			templateStyle.setAlignment(HorizontalAlignment.CENTER);
			break;
		}

		// 데이터 수직 정렬.
		switch (vAlignment) {
		case VALIGN_TOP:
			templateStyle.setVerticalAlignment(VerticalAlignment.TOP);
			break;

		case VALIGN_MIDDLE:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;

		case VALIGN_BOTTOM:
			templateStyle.setVerticalAlignment(VerticalAlignment.BOTTOM);
			break;

		default:
			templateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			break;
		}

		return templateStyle;
	}
	
	public static void setExcelMerge(XSSFSheet sheet, List<HashMap<String, Integer>> mergeMap) {
		for (HashMap<String, Integer> hashMap : mergeMap) {			
			LOG.debug("hashMap sr :" + hashMap.get("sr") + ", er :" + hashMap.get("er") + ", sc :" + hashMap.get("sc") + ", ec :" + hashMap.get("ec"));
			//cell 머지(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(hashMap.get("sr"),hashMap.get("er"),hashMap.get("sc"),hashMap.get("ec")));
		}
	}
}
