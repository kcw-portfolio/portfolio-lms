package com.chonnam.clu.excel.download.programs;

import static java.util.Objects.nonNull;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;

import com.chonnam.clu.excel.download.CommonExcelUtil;
import com.chonnam.clu.excel.utils.ExcelStyle;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.dto.ProgramReportDto;

/*
 * 사용안함
 */
public class ProgramReportExcelMake {

	private final Logger LOG = LogManager.getLogger(ProgramReportExcelMake.class);

	// 프로그램 중간 보고서 목록 excel export-프로그램 중간 보고서  조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingProgramProgressReportList(HttpServletRequest request, List<ProgramReportDto> programReportDtoList,
			String filePath) {
		try {

			// 임의의 VO가 되주는 MAP 객체
			Map<String, Object> map = null;
			// 가상 DB조회후 목록을 담을 LIST객체
			ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
			ArrayList<String> columnList = new ArrayList<String>();
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			XSSFSheet sheet = workbook.createSheet("시트명");
			// 엑셀의 행
			XSSFRow row = null;
			// 엑셀의 셀
			XSSFCell cell = null;

			int iRow = 0;
			int j = 0;
			if (programReportDtoList != null && programReportDtoList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				row = sheet.createRow((short) iRow);
				setExcelHeaderReportDefault(workbook, sheet, row, iRow);
				// 타이틀 생성 End--------------------------------------
				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < programReportDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyReportDefault(workbook, sheet, row, programReportDtoList.get(i), iRow);	
				}
			}
			
			// ※시트 기본 스타일 적용 - 데이터를 채운후 열조정 처리 할것
			sheet = ExcelStyle.getSheetDefaultStyle(sheet, true);

			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			// return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	// 프로그램 중간 보고서 목록 excel export-프로그램 중간 보고서  조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingProgramCompleteReportList(HttpServletRequest request, List<ProgramReportDto> programReportDtoList,
			String filePath) {
		try {

			// 임의의 VO가 되주는 MAP 객체
			Map<String, Object> map = null;
			// 가상 DB조회후 목록을 담을 LIST객체
			ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
			ArrayList<String> columnList = new ArrayList<String>();
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			XSSFSheet sheet = workbook.createSheet("시트명");
			// 엑셀의 행
			XSSFRow row = null;
			// 엑셀의 셀
			XSSFCell cell = null;

			int iRow = 0;
			int j = 0;
			if (programReportDtoList != null && programReportDtoList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				row = sheet.createRow((short) iRow);
				setExcelHeaderReportDefault(workbook, sheet, row, iRow);
				// 타이틀 생성 End--------------------------------------
				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < programReportDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyReportDefault(workbook, sheet, row, programReportDtoList.get(i), iRow);	
				}
			}
			
			// ※시트 기본 스타일 적용 - 데이터를 채운후 열조정 처리 할것
			sheet = ExcelStyle.getSheetDefaultStyle(sheet, true);

			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			// return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}


	//헤더 처리
	public void setExcelHeaderReportDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);

		// 엑셀의 셀
		XSSFCell cell = null;
		// 타이틀 생성 Start--------------------------------------
		int j = 0;
		cell = row.createCell(j);
		cell.setCellValue("No");
		cell.setCellStyle(headerStyleStringCenterMiddle);		
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("프로그램상태");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("운영기간");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		/*
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("개설자");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		*/		
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("차수");
		cell.setCellStyle(headerStyleStringCenterMiddle);	
		
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("담당자");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue("담당자 연락처");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 12;
		cell = row.createCell(j);
		cell.setCellValue("제출일");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 13;
		cell = row.createCell(j);
		cell.setCellValue("프로그램 내용 및 결과 요약");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		// 타이틀 생성 End--------------------------------------

	}
	
	//개별 데이터 처리
	public void setExcelBodyReportDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, ProgramReportDto dto,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleLongCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_LONG, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
	
		int j = 0;
		
		// 번호-실제 Seq가 아닌 데이터가 채워지는 순서로 번호 추가
		j = 0;
		cell = row.createCell(j);
		//cell.setCellValue(dto.getSeq());
		cell.setCellValue(iRow-1);	//타이틀이 포함됨
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		//연차
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getAnnual().getName());		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//대학교
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getUniversity().getName());		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//트랙
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getCourse().getName());		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//프로그램명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getName());		
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		//프로그램 코드
		j = 5;
		cell = row.createCell(j);
		if(nonNull(dto.getProgram().getProgramCode())) {
			cell.setCellValue(dto.getProgram().getProgramCode());	
		}	
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//프로그램 상태
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getProgramStatusName());		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//운영기간
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(dto.getProgram().getScheduleDate());		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//개설자
		/*
		j = 8;
		cell = row.createCell(j);
		if(nonNull(dto.getProgram().getReceiptStaff()) && nonNull(dto.getProgram().getReceiptStaff().getName())) {
			cell.setCellValue(dto.getProgram().getReceiptStaff().getName());	
		}	
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		*/
		
		//분류(중간/최종)
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(dto.getReportType().name() =="PROGRESS" ? "중간"  : "최종");		
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//차수
		j = 9;
		cell = row.createCell(j);		
		if("PROGRESS".equals(dto.getReportType().name())) {
			if(nonNull(dto.getDegree())) {
				cell.setCellValue(dto.getDegree() + " 차");	
			}
		} else {
			cell.setCellValue("최종");	
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
				
		//담당자
		j = 10;
		cell = row.createCell(j);
		if(nonNull(dto.getSender())) {
			cell.setCellValue(dto.getSender());	
		}	
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//연락처
		j = 11;
		cell = row.createCell(j);
		if(nonNull(dto.getSenderPhone())) {
			cell.setCellValue(dto.getSenderPhone());	
		}	
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//제출일
		j = 12;
		cell = row.createCell(j);
		if(nonNull(dto.getSubmitDate())) {
			cell.setCellValue(dto.getSubmitDate());	
		}	
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//프로그램 요약 및 내용
		j = 13;
		cell = row.createCell(j);
		if(nonNull(dto.getContent()) && nonNull(dto.getContent().getProgramContent())) {
			cell.setCellValue(dto.getContent().getProgramContent());	
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
				

	}

}
