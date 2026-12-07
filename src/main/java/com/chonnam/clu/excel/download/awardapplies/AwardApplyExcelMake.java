package com.chonnam.clu.excel.download.awardapplies;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;

import com.chonnam.clu.program.dto.AwardApplyDetailDto;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.ClientAnchor.AnchorType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.download.CommonExcelUtil;
import com.chonnam.clu.excel.utils.ExcelStyle;
import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.University;

public class AwardApplyExcelMake {

	private final Logger LOG = LogManager.getLogger(AwardApplyExcelMake.class);

	// 장학금 수혜자 목록 1번째줄 field index--------------------------
	final int ANNUAL_TITLE = 0;					//연차 제목
	final int ANNUAL_DATA = 1;					//연차 이름
	final int ANNUAL_MERGE_1 = 2;				//연차 병합1
	final int ANNUAL_MERGE_2 = 3;				//연차 병합2
	final int UNIVERSITY_TITLE = 4;				//대학교 제목
	final int UNIVERSITY_DATA = 5;				//대학교 이름
	final int UNIVERSITY_MERGE_1 = 6;			//대학교 병합1
	final int UNIVERSITY_MERGE_2 = 7;			//대학교 병합2
	final int COURSE_TITLE = 8;					//트랙 제목
	final int COURSE_DATA = 9;					//트랙 이름
	final int COURSE_MERGE_1 = 10;				//트랙 병합1
	final int COURSE_MERGE_2 = 11;				//트랙 병합2	
	//-------------------------------------------------------
	
	// 장학금 수혜자 목록 2번째줄 field index--------------------------
	final int PROGRAM_NAME_TITLE = 0;			//프로그램명 제목
	final int PROGRAM_NAME_DATA = 1;			//프로그램명
	final int PROGRAM_NAME_MERGE_1 = 2;			//프로그램명 병합1
	final int PROGRAM_NAME_MERGE_2 = 3;			//프로그램명 병합2
	final int PROGRAM_NAME_MERGE_3 = 4;			//프로그램명 병합3
	final int PROGRAM_NAME_MERGE_4 = 5;			//프로그램명 병합4	
	final int PROGRAM_NAME_MERGE_5 = 6;			//프로그램명 병합5
	final int PROGRAM_NAME_MERGE_6 = 7;			//프로그램명 병합5
	final int PROGRAM_CODE_TITLE = 8;			//프로그램 코드 제목
	final int PROGRAM_CODE_DATA = 9;			//프로그램 코드
	final int PROGRAM_CODE_MERGE_1 = 10;			//프로그램 코드 병합1
	final int PROGRAM_CODE_MERGE_2 = 11;			//프로그램 코드 병합2	
	//-------------------------------------------------------
	
	// 장학금 수혜자 목록 3번째줄 field index--------------------------
	final int PROGRAM_PERIOD_TITLE = 0;			//프로그램기간 제목
	final int PROGRAM_PERIOD_DATA = 1;			//프로그램기간
	final int PROGRAM_PERIOD_MERGE_1 = 2;			//프로그램기간 병합1
	final int PROGRAM_PERIOD_MERGE_2 = 3;			//프로그램기간 병합2
	final int PROGRAM_PERIOD_MERGE_3 = 4;			//프로그램기간 병합3	
	final int PROGRAM_PERIOD_MERGE_4 = 5;			//프로그램기간 병합4
	final int PROGRAM_PERIOD_MERGE_5 = 6;			//프로그램기간 병합5
	final int PROGRAM_PERIOD_MERGE_6 = 7;			//프로그램기간 병합6
	final int PROGRAM_PERIOD_MERGE_7 = 8;			//프로그램기간 병합7
	final int PROGRAM_PERIOD_MERGE_8 = 9;			//프로그램기간 병합8
	final int PROGRAM_PERIOD_MERGE_9 = 10;			//프로그램기간 병합9
	final int PROGRAM_PERIOD_MERGE_10 = 11;			//프로그램기간 병합10	
	//-------------------------------------------------------
		
	// 장학금 수혜자 목록 4번째줄 field index--------------------------
	final int NO = 0;						//No
	final int GUB = 1;						//구분
	final int UNIVERSITY = 2;				//대학교
	final int COURSE = 3;					//트랙
	final int DEPARTMENT = 4;				//학부/학과	
	final int STUDENT_NAME = 5;				//이름
	final int STUDENT_NO = 6;				//학번
	final int PHONE = 7;					//연락처
	final int EMAIL = 8;					//이메일
	final int AMOUNT = 9;					//금액
	final int BANK = 10;					//은행
	final int ACCOUNT = 11;					//계좌번호
	//-------------------------------------------------------
			
	//final String AWARDAPPLY_PRINT_EXCEL_FILE = "장학금 지급신청서 양식_1_v1.1.xlsx";
	private String AWARDAPPLY_PRINT_EXCEL_FILE = "장학금 지급신청서 양식";
	
	//  장학금 목록 excel export
	public ResponseEntity<?> downloadExcelMakingAwardApplyList(HttpServletRequest request,
			List<AwardApplyDto> awardApplyDtoList, String filePath) {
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

			// 임의의 DB데이터 조회
			if (awardApplyDtoList != null && awardApplyDtoList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------				
				setExcelHeaderDefaultList(workbook, sheet, row, iRow);
				
				// 타이틀 생성 End--------------------------------------

				iRow++;
				int j=0;
				// for(Map<String,Object>mapobject : list){
				for (AwardApplyDto awardApplyDto : awardApplyDtoList) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyDefaultList(workbook, sheet, row, awardApplyDto, iRow);
					
					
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
			//ResponseEntity<Resource> result = getResourceResponseEntity(request, filePath);
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	//  장학금 수혜자 목록 excel export
	//List<AwardApplyDetail> awardApplyDetailList,
	public ResponseEntity<?> downloadExcelMakingAwardApplyStudentList(HttpServletRequest request,
			AwardApply awardApply,
			 String filePath) {
		try {

			List<AwardApplyDetail> awardApplyDetailList = awardApply.getAwardApplyDetails();;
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

			// 임의의 DB데이터 조회
			if (awardApplyDetailList != null && awardApplyDetailList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------				
				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, awardApply);
				
				//iRow++;
				iRow =3;
				
				row = sheet.createRow((short) iRow);
				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, null);
				
				// 타이틀 생성 End--------------------------------------

				iRow++;
				int j=0;
				// for(Map<String,Object>mapobject : list){
				for (AwardApplyDetail awardApplyDetail : awardApplyDetailList) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyDefaultStudentList(workbook, sheet, row, awardApplyDetail, iRow);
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
			//ResponseEntity<Resource> result = getResourceResponseEntity(request, filePath);
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

		//  장학금 수혜자 목록(프로그램별) excel export
	//List<AwardApplyDetail> awardApplyDetailList,
	public ResponseEntity<?> downloadExcelMakingAwardApplyByProgramStudentList(HttpServletRequest request,
																			   List<AwardApplyDetailDto> awardApplyDetailDtoList,
																	  String filePath) {
		
		AwardApply awardApply = null;
		try {

			if(awardApplyDetailDtoList.size() >0 ) {				
				awardApply = awardApplyDetailDtoList.get(0).getAwardApply();
			}
			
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

			// 임의의 DB데이터 조회
			if (awardApplyDetailDtoList != null && awardApplyDetailDtoList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, awardApply);
				// 타이틀 생성 End--------------------------------------

				//iRow++;
				iRow=3;
				
				row = sheet.createRow((short) iRow);
				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, null);
				iRow++;
				
				int j=0;
				// for(Map<String,Object>mapobject : list){
				for (AwardApplyDetailDto awardApplyDetailDto : awardApplyDetailDtoList) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyDefaultByProgramStudentList(workbook, sheet, row, awardApplyDetailDto, iRow);
				}
				
//				int iRow = 0;
//				row = sheet.createRow((short) iRow);
//				// 타이틀 생성 Start--------------------------------------				
//				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, awardApply);
//				
//				//iRow++;
//				iRow =3;
//				
//				row = sheet.createRow((short) iRow);
//				setExcelHeaderDefaultStudentList(workbook, sheet, row, iRow, null);
//				
//				// 타이틀 생성 End--------------------------------------
//
//				iRow++;
//				int j=0;
//				// for(Map<String,Object>mapobject : list){
//				for (AwardApplyDetail awardApplyDetail : awardApplyDetailList) {
//					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
//					row = sheet.createRow((short) iRow);
//					iRow++;
//					setExcelBodyDefaultStudentList(workbook, sheet, row, awardApplyDetail, iRow);
//				}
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
			//ResponseEntity<Resource> result = getResourceResponseEntity(request, filePath);
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);

			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	//장학금 목록 헤더 처리
	public void setExcelHeaderDefaultList(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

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
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("프로그램");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("사업단 명칭");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("지원기관");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("담당자");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("연락처");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("지급신청액");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		// 타이틀 생성 End--------------------------------------

	}
	
	//장학금 목록 개별 데이터 처리(gub: 0)
	public void setExcelBodyDefaultList(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, AwardApplyDto dto,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleLongCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_LONG, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 번호-실제 Seq가 아닌 데이터가 채워지는 순서로 번호 추가
		j = 0; 
		cell = row.createCell(j);
		//cell.setCellValue(dto.getSeq());
		cell.setCellValue(iRow-1);	//타이틀이 포함됨
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		j = 1; // 대학교
		cell = row.createCell(j);
		if (dto.getProgram() != null) {
			Program program = dto.getProgram();
			if (program.getUniversity() != null) {
				University university = program.getUniversity();
				cell.setCellValue(university.getName());
			} else {
				cell.setCellValue("");
			}
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		j = 2; // 트랙
		cell = row.createCell(j);
		if (dto.getProgram() != null) {
			Program program = dto.getProgram();
			if (program.getUniversity() != null) {
				Course course = program.getCourse();
				cell.setCellValue(course.getName());
			} else {
				cell.setCellValue("");
			}
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		j = 3; // 프로그램
		cell = row.createCell(j);
		if (dto.getProgram() != null) {
			Program program = dto.getProgram();
			cell.setCellValue(program.getName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
				
		j = 4; // 사업단명칭
		cell = row.createCell(j);
		if (dto.getBusinessTeam() != null) {
			cell.setCellValue(dto.getBusinessTeam());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		j = 5; // 지원기관
		cell = row.createCell(j);
		if (dto.getOrganization() != null) {
			cell.setCellValue(dto.getOrganization());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		j = 6; // 담당자
		cell = row.createCell(j);
		if (dto.getApplyName() != null) {
			cell.setCellValue(dto.getApplyName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		j = 7; // 연락처
		cell = row.createCell(j);
		if (dto.getApplyPhone() != null) {
			cell.setCellValue(dto.getApplyPhone());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		j = 8; // 지급신청액
		cell = row.createCell(j);
		if (dto.getTotalAmount() != null) {
			cell.setCellValue(dto.getTotalAmount());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
	}
	
	//장학금 수혜자 목록 헤더 처리
	public void setExcelHeaderDefaultStudentList(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow, AwardApply awardApply) {

		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd");
		
		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		// 엑셀의 셀
		XSSFCell cell = null;
		// 타이틀 생성 Start--------------------------------------
		if(row.getRowNum() == 0) {
			
			//1번째줄 타이틀 시작-------------------------------------
			cell = row.createCell(ANNUAL_TITLE);
			cell.setCellValue("연차");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(ANNUAL_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getAnnual() != null &&  awardApply.getProgram().getAnnual().getName() != null) {				
				cell.setCellValue(awardApply.getProgram().getAnnual().getName());
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}
	
			cell = row.createCell(ANNUAL_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			cell = row.createCell(ANNUAL_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), ANNUAL_DATA, ANNUAL_MERGE_2));
						
			cell = row.createCell(UNIVERSITY_TITLE);
			cell.setCellValue("대학교");
			cell.setCellStyle(headerStyleStringCenterMiddle);
				
			cell = row.createCell(UNIVERSITY_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getUniversity() != null &&  awardApply.getProgram().getUniversity().getName() != null) {				
				cell.setCellValue(awardApply.getProgram().getUniversity().getName());
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}
			//병합된 셀의 테두리를 만들기 위해 아래 빈내용의 셀들 만들어야 함
			cell = row.createCell(UNIVERSITY_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			cell = row.createCell(UNIVERSITY_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), UNIVERSITY_DATA, UNIVERSITY_MERGE_2));
			
			cell = row.createCell(COURSE_TITLE);
			cell.setCellValue("트랙");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(COURSE_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getCourse() != null &&  awardApply.getProgram().getCourse().getName() != null) {				
				cell.setCellValue(awardApply.getProgram().getCourse().getName());
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}
		
			cell = row.createCell(COURSE_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			cell = row.createCell(COURSE_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), COURSE_DATA, COURSE_MERGE_2));
			//1번째줄 타이틀 끝-------------------------------------
			
			//2번째줄 타이틀 시작-------------------------------------
			row = sheet.createRow((short) row.getRowNum()+1);
			
			
			cell = row.createCell(PROGRAM_NAME_TITLE);
			cell.setCellValue("프로그램명");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
						
			cell = row.createCell(PROGRAM_NAME_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {				
				cell.setCellValue(awardApply.getProgram().getName());
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}
			//병합된 셀의 테두리를 만들기 위해 아래 빈내용의 셀들 만들어야 함
				
			cell = row.createCell(PROGRAM_NAME_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
				
			cell = row.createCell(PROGRAM_NAME_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
							
			cell = row.createCell(PROGRAM_NAME_MERGE_3);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			cell = row.createCell(PROGRAM_NAME_MERGE_4);
			cell.setCellStyle(bodyStyleStringLeftMiddle);

			cell = row.createCell(PROGRAM_NAME_MERGE_5);
			cell.setCellStyle(bodyStyleStringLeftMiddle);		
			
			cell = row.createCell(PROGRAM_NAME_MERGE_6);
			cell.setCellStyle(bodyStyleStringLeftMiddle);			
						
			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), PROGRAM_NAME_DATA, PROGRAM_NAME_MERGE_6));

			cell = row.createCell(PROGRAM_CODE_TITLE);
			cell.setCellValue("프로그램코드");
			cell.setCellStyle(headerStyleStringCenterMiddle);			
			
			cell = row.createCell(PROGRAM_CODE_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getProgramCode() != null) {				
				cell.setCellValue(awardApply.getProgram().getProgramCode());
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}
			
			cell = row.createCell(PROGRAM_CODE_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			cell = row.createCell(PROGRAM_CODE_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), PROGRAM_CODE_DATA, PROGRAM_CODE_MERGE_2));
			//2번째줄 타이틀 끝-------------------------------------
			
			//3번째줄 타이틀 시작-------------------------------------
			row = sheet.createRow((short) row.getRowNum()+1);
			
			cell = row.createCell(PROGRAM_PERIOD_TITLE);
			cell.setCellValue("프로그램기간");
			cell.setCellStyle(headerStyleStringCenterMiddle);
									
			cell = row.createCell(PROGRAM_PERIOD_DATA);
			if(awardApply.getProgram() != null && awardApply.getProgram().getScheduleStartDate() != null && awardApply.getProgram().getScheduleEndDate() != null) {				
				cell.setCellValue(transFormat.format(awardApply.getProgram().getScheduleStartDate()) +" ~ " + transFormat.format(awardApply.getProgram().getScheduleEndDate()));
				cell.setCellStyle(bodyStyleStringLeftMiddle);
			}			
			
			//병합된 셀의 테두리를 만들기 위해 아래 빈내용의 셀들 만들어야 함
			cell = row.createCell(PROGRAM_PERIOD_MERGE_1);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
	
			cell = row.createCell(PROGRAM_PERIOD_MERGE_2);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
	
			cell = row.createCell(PROGRAM_PERIOD_MERGE_3);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
	
			cell = row.createCell(PROGRAM_PERIOD_MERGE_4);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			cell = row.createCell(PROGRAM_PERIOD_MERGE_5);
			cell.setCellStyle(bodyStyleStringLeftMiddle);

			cell = row.createCell(PROGRAM_PERIOD_MERGE_6);
			cell.setCellStyle(bodyStyleStringLeftMiddle);

			cell = row.createCell(PROGRAM_PERIOD_MERGE_7);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			cell = row.createCell(PROGRAM_PERIOD_MERGE_8);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
			
			cell = row.createCell(PROGRAM_PERIOD_MERGE_9);
			cell.setCellStyle(bodyStyleStringLeftMiddle);
				
			cell = row.createCell(PROGRAM_PERIOD_MERGE_10);
			cell.setCellStyle(bodyStyleStringLeftMiddle);

			// merge(시작행index, 끝행index, 시작열index, 끝열index)
			sheet.addMergedRegion(new CellRangeAddress(row.getRowNum(),row.getRowNum(), PROGRAM_PERIOD_DATA, PROGRAM_PERIOD_MERGE_10));
			//3번째줄 타이틀 끝-------------------------------------
			
		} else {
			cell = row.createCell(NO);
			cell.setCellValue("No");
			cell.setCellStyle(headerStyleStringCenterMiddle);

			cell = row.createCell(GUB);
			cell.setCellValue("구분");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(UNIVERSITY);
			cell.setCellValue("대학교");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(COURSE);
			cell.setCellValue("트랙");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(DEPARTMENT);
			cell.setCellValue("학부/학과");
			cell.setCellStyle(headerStyleStringCenterMiddle);
							
			cell = row.createCell(STUDENT_NAME);
			cell.setCellValue("이름");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(STUDENT_NO);
			cell.setCellValue("학번");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(PHONE);
			cell.setCellValue("연락처");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(EMAIL);
			cell.setCellValue("이메일");
			cell.setCellStyle(headerStyleStringCenterMiddle);

			cell = row.createCell(AMOUNT);
			cell.setCellValue("금액");
			cell.setCellStyle(headerStyleStringCenterMiddle);

			cell = row.createCell(BANK);
			cell.setCellValue("은행");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(ACCOUNT);
			cell.setCellValue("계좌번호");
			cell.setCellStyle(headerStyleStringCenterMiddle);
		}		
		
		// 타이틀 생성 End--------------------------------------

	}
	
	//장학금 수혜자 목록 개별 데이터 처리(gub: 0)
	public void setExcelBodyDefaultStudentList(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, AwardApplyDetail awardApplyDetail,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleLongCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_LONG, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 번호-실제 Seq가 아닌 데이터가 채워지는 순서로 번호 추가
		cell = row.createCell(NO);
		//cell.setCellValue(dto.getSeq());
		cell.setCellValue(row.getRowNum()-3);	//타이틀이 포함됨
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		cell = row.createCell(GUB);		
		cell.setCellValue("장학금");	//구분
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		cell = row.createCell(UNIVERSITY);
		if (awardApplyDetail.getUniversityName() != null) {
			cell.setCellValue(awardApplyDetail.getUniversityName());			
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(COURSE);
		if (awardApplyDetail.getCourseName() != null) {			
			cell.setCellValue(awardApplyDetail.getCourseName());			
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(DEPARTMENT);
		if (awardApplyDetail.getDepartmentName() != null) {
			cell.setCellValue(awardApplyDetail.getDepartmentName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
			
		cell = row.createCell(STUDENT_NAME);
		if (awardApplyDetail.getStudentName() != null) {
			cell.setCellValue(awardApplyDetail.getStudentName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(STUDENT_NO);
		if (awardApplyDetail.getStudentNo() != null) {
			cell.setCellValue(awardApplyDetail.getStudentNo());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(PHONE);
		if (awardApplyDetail.getPhone() != null) {
			cell.setCellValue(awardApplyDetail.getPhone());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(EMAIL);
		if (awardApplyDetail.getEmail() != null) {
			cell.setCellValue(awardApplyDetail.getEmail());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(AMOUNT);
		if (awardApplyDetail.getAmount() != null) {
			cell.setCellValue(awardApplyDetail.getAmount());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		cell = row.createCell(BANK);
		if (awardApplyDetail.getBank() != null) {
			cell.setCellValue(awardApplyDetail.getBank());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(ACCOUNT);
		if (awardApplyDetail.getAccount() != null) {
			cell.setCellValue(awardApplyDetail.getAccount());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
	}
	

	//장학금 수혜자 목록 개별 데이터 처리(gub: 0)
	public void setExcelBodyDefaultByProgramStudentList(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, AwardApplyDetailDto awardApplyDetailDto,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleLongCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_LONG, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 번호-실제 Seq가 아닌 데이터가 채워지는 순서로 번호 추가
		cell = row.createCell(NO);
		//cell.setCellValue(dto.getSeq());
		cell.setCellValue(row.getRowNum()-3);	//타이틀이 포함됨
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		cell = row.createCell(GUB);		
		cell.setCellValue("장학금");	//구분
		cell.setCellStyle(bodyStyleLongCenterMiddle);
		
		cell = row.createCell(UNIVERSITY);
		if (awardApplyDetailDto.getUniversityName() != null) {
			cell.setCellValue(awardApplyDetailDto.getUniversityName());			
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(COURSE);
		if (awardApplyDetailDto.getCourseName() != null) {			
			cell.setCellValue(awardApplyDetailDto.getCourseName());			
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(DEPARTMENT);
		if (awardApplyDetailDto.getDepartmentName() != null) {
			cell.setCellValue(awardApplyDetailDto.getDepartmentName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		
				
		cell = row.createCell(STUDENT_NAME);
		if (awardApplyDetailDto.getStudentName() != null) {
			cell.setCellValue(awardApplyDetailDto.getStudentName());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(STUDENT_NO);
		if (awardApplyDetailDto.getStudentNo() != null) {
			cell.setCellValue(awardApplyDetailDto.getStudentNo());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(PHONE);
		if (awardApplyDetailDto.getPhone() != null) {
			cell.setCellValue(awardApplyDetailDto.getPhone());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(EMAIL);
		if (awardApplyDetailDto.getEmail() != null) {
			cell.setCellValue(awardApplyDetailDto.getEmail());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(AMOUNT);
		if (awardApplyDetailDto.getAmount() != null) {
			cell.setCellValue(awardApplyDetailDto.getAmount());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		cell = row.createCell(BANK);
		if (awardApplyDetailDto.getBank() != null) {
			cell.setCellValue(awardApplyDetailDto.getBank());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		cell = row.createCell(ACCOUNT);
		if (awardApplyDetailDto.getAccount() != null) {
			cell.setCellValue(awardApplyDetailDto.getAccount());
		} else {
			cell.setCellValue("");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
	}
	
	
	// 장학금 신청서 출력
	public void printExcelMaking(FilePathProperties filePathProperties, AwardApply awardApply, String[] arr) {

		try {
			
			Date date = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyy년 M월 d일");
			SimpleDateFormat format1 = new SimpleDateFormat("yyyyMMdd");
			String year = format1.format(date).substring(0, 4);
			String acceptDate = null;
			String birthDate = null;
			String genderNum = null;
			String survey = null;

			String path = null;
			String version = "xlsx";
			
			Workbook workbook = null;
			// Workbook 취득.
			Integer countType = 10;
			if(awardApply.getAwardApplyDetails().size() <= 10) {
				countType=10;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 41, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 52, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 57, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(56);
					anchor1.setRow2(62);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			} else if(awardApply.getAwardApplyDetails().size() > 10 && awardApply.getAwardApplyDetails().size() <=11 ) {
				countType=11;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 43, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 54, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 59, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(58);
					anchor1.setRow2(64);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}	
			else if(awardApply.getAwardApplyDetails().size() > 11 && awardApply.getAwardApplyDetails().size() <=12 ) {
				countType=12;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 45, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 56, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 61, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정				
					anchor1.setRow1(60);
					anchor1.setRow2(66);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}		
			
			//13
			else if(awardApply.getAwardApplyDetails().size() > 12 && awardApply.getAwardApplyDetails().size() <=13 ) {
				countType=13;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 47, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 58, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 63, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(62);
					anchor1.setRow2(68);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}		
			
			//14
			else if(awardApply.getAwardApplyDetails().size() > 13 && awardApply.getAwardApplyDetails().size() <=14 ) {
				countType=14;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 49, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 60, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet,65, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(64);
					anchor1.setRow2(70);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}		
			//15
			else if(awardApply.getAwardApplyDetails().size() > 14 && awardApply.getAwardApplyDetails().size() <=15 ) {
				countType=15;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 51, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 62, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 67, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(65);
					anchor1.setRow2(72);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}		
			//16
			else if(awardApply.getAwardApplyDetails().size() > 15 && awardApply.getAwardApplyDetails().size() <=16 ) {
				countType=16;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 53, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 64, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 69, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(67);
					anchor1.setRow2(74);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						/*
						if (awardApplyDetail.getClassificationName() != null) {
							getCell(sheet, (19+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
						}
						*/
						if (awardApplyDetail.getUniversityName() != null) {
							getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
						}
						if (awardApplyDetail.getCourseName() != null) {
							getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
						}
						if (awardApplyDetail.getDepartmentName()!= null) {
							getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
						}
//						if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//							getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//						}
						if (awardApplyDetail.getStudentName()!= null) {
							getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
						}
						if (awardApplyDetail.getStudentNo()!= null) {
							getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
						}
						if (awardApplyDetail.getBank()!= null) {
							getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
						}
						if (awardApplyDetail.getAccount()!= null) {
							getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
						}
					}
					
				}
			}		
			//17~34
			else if(awardApply.getAwardApplyDetails().size() > 16 && awardApply.getAwardApplyDetails().size() <=34 ) {
				countType=17;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 97, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 108, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 113, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(111);
					anchor1.setRow2(118);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						if(i <= 15) {
							/*
							if (awardApplyDetail.getClassificationName() != null) {
								getCell(sheet, (21+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
							}
							*/
							if (awardApplyDetail.getUniversityName() != null) {
								getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
							}
							if (awardApplyDetail.getCourseName() != null) {
								getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
							}
							if (awardApplyDetail.getDepartmentName()!= null) {
								getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
							}
//							if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//								getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//							}
							if (awardApplyDetail.getStudentName()!= null) {
								getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
							}
							if (awardApplyDetail.getStudentNo()!= null) {
								getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
							}
							if (awardApplyDetail.getBank()!= null) {
								getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
							}
						} else {
							/*
							if (awardApplyDetail.getClassificationName() != null) {
								getCell(sheet, (61+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
							}
							*/
							if (awardApplyDetail.getUniversityName() != null) {
								getCell(sheet, (61+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
							}
							if (awardApplyDetail.getCourseName() != null) {
								getCell(sheet, (61+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
							}
							if (awardApplyDetail.getDepartmentName()!= null) {
								getCell(sheet, (61+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
							}
//							if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//								getCell(sheet, (61+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//							}
							if (awardApplyDetail.getStudentName()!= null) {
								getCell(sheet, (61+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
							}
							if (awardApplyDetail.getStudentNo()!= null) {
								getCell(sheet, (61+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (61+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
							}
							if (awardApplyDetail.getBank()!= null) {
								getCell(sheet, (61+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (61+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
							}
						}
						
					}
					
				}
			}		
			//35~54
			else if(awardApply.getAwardApplyDetails().size() > 34 && awardApply.getAwardApplyDetails().size() <=54 ) {
				countType=35;
				
				//장학금 지급신청서 양식_1_v1.1.xlsx			
				workbook = getWorkbook(
						filePathProperties.getForms() + File.separator + AWARDAPPLY_PRINT_EXCEL_FILE+"_"+countType+"_"+"v1.1.xlsx", version);

				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

				// Workbook안에 시트 취득
				Sheet sheet = workbook.getSheetAt(0);
				// Sheet에서 셀 취득 후 데이터 설정

				// 고정부분 시작
				if (awardApply.getBusinessTeam() != null) {				
					getCell(sheet, 7, 5).setCellValue(awardApply.getBusinessTeam());	//사업단명
				}
				if (awardApply.getOrganization() != null) {
					getCell(sheet, 7, 21).setCellValue(awardApply.getOrganization()); // 지원기관
				}
				if (awardApply.getApplyName() != null) {
					getCell(sheet, 9, 5).setCellValue(awardApply.getApplyName()); // 대학/담당자
				}			
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 9, 21).setCellValue(awardApply.getApplyPhone());  // 연락처
				}					
				if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
					getCell(sheet, 11, 5).setCellValue(awardApply.getProgram().getName()); // 프로그램명
				}
				
				if (awardApply.getTotalAmount() != null) {
					getCell(sheet, 11, 21).setCellValue(awardApply.getTotalAmount());  // 지급신청액
					getCell(sheet, 141, 20).setCellValue(awardApply.getTotalAmount()); // 금액	
				}				
				
				if (awardApply.getApplyDate() !=null) {
					getCell(sheet, 152, 10).setCellValue(format.format(awardApply.getApplyDate())); // 신청일자
				}
				if (awardApply.getStaff() != null && awardApply.getStaff().getName() !=null) {
					getCell(sheet, 157, 16).setCellValue(awardApply.getStaff().getName()); // 신청자 이름
				}
				
				// 도장 이미지
				// 도장 이미지 없는 경우 예외 처리
				if (arr[0] != null) {
					InputStream inputStream1 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
							+ "pic" + File.separator + year + File.separator + arr[0]);
					byte[] bytes1 = IOUtils.toByteArray(inputStream1);
					int pictureIdx1 = workbook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
					inputStream1.close();

					CreationHelper helper1 = workbook.getCreationHelper();
					Drawing drawing1 = sheet.createDrawingPatriarch();
					ClientAnchor anchor1 = helper1.createClientAnchor();

					// 이미지를 출력할 CELL 위치 선정
				
					anchor1.setRow1(155);
					anchor1.setRow2(162);
					anchor1.setCol1(22);
					anchor1.setCol2(26);

					// 이미지 그리기
					anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

					// 증명사진 없는 경우 예외 처리
					Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
					// 이미지 사이즈 비율 설정
					// pict1.resize();
				}
				
				//루프데이터 처리
				List<AwardApplyDetail> awardApplyDetails=awardApply.getAwardApplyDetails();
				if(awardApplyDetails != null) {
					AwardApplyDetail awardApplyDetail = null;					
					for (int i = 0; i < awardApplyDetails.size(); i++) {
						awardApplyDetail = awardApplyDetails.get(i);
					
						//2행씩 더해짐
						if(i <= 15) {
							/*
							if (awardApplyDetail.getClassificationName() != null) {
								getCell(sheet, (21+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
							}
							*/
							if (awardApplyDetail.getUniversityName() != null) {
								getCell(sheet, (21+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
							}
							if (awardApplyDetail.getCourseName() != null) {
								getCell(sheet, (21+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
							}
							if (awardApplyDetail.getDepartmentName()!= null) {
								getCell(sheet, (21+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
							}
//							if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//								getCell(sheet, (21+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//							}
							if (awardApplyDetail.getStudentName()!= null) {
								getCell(sheet, (21+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
							}
							if (awardApplyDetail.getStudentNo()!= null) {
								getCell(sheet, (21+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (21+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
							}
							if (awardApplyDetail.getBank()!= null) {
								getCell(sheet, (21+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (21+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
							}
						} else if(i > 15 && i <=33) {
							/*
							if (awardApplyDetail.getClassificationName() != null) {
								getCell(sheet, (61+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
							}
							*/
							if (awardApplyDetail.getUniversityName() != null) {
								getCell(sheet, (61+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
							}
							if (awardApplyDetail.getCourseName() != null) {
								getCell(sheet, (61+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
							}
							if (awardApplyDetail.getDepartmentName()!= null) {
								getCell(sheet, (61+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
							}
//							if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//								getCell(sheet, (61+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//							}
							if (awardApplyDetail.getStudentName()!= null) {
								getCell(sheet, (61+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
							}
							if (awardApplyDetail.getStudentNo()!= null) {
								getCell(sheet, (61+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (61+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
							}
							if (awardApplyDetail.getBank()!= null) {
								getCell(sheet, (61+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (61+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
							}
						} else {
							/*
							if (awardApplyDetail.getClassificationName() != null) {
								getCell(sheet, (105+i), 0).setCellValue(awardApplyDetail.getClassificationName()); // 구분
							}
							*/
							if (awardApplyDetail.getUniversityName() != null) {
								getCell(sheet, (105+i*2), 0).setCellValue(awardApplyDetail.getUniversityName()); // 대학교
							}
							if (awardApplyDetail.getCourseName() != null) {
								getCell(sheet, (105+i*2), 4).setCellValue(awardApplyDetail.getCourseName()); // 트랙
							}
							if (awardApplyDetail.getDepartmentName()!= null) {
								getCell(sheet, (105+i*2), 8).setCellValue(awardApplyDetail.getDepartmentName()); // 학부/학과
							}
//							if (awardApply.getProgram() != null && awardApply.getProgram().getName() != null) {
//								getCell(sheet, (105+i*2), 13).setCellValue(awardApply.getProgram().getName()); // 프로그램명
//							}
							if (awardApplyDetail.getStudentName()!= null) {
								getCell(sheet, (105+i*2), 13).setCellValue(awardApplyDetail.getStudentName()); // 이름
							}
							if (awardApplyDetail.getStudentNo()!= null) {
								getCell(sheet, (105+i*2), 16).setCellValue(awardApplyDetail.getStudentNo()); // 학번
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (105+i*2), 20).setCellValue(awardApplyDetail.getAmount()); // 금액						
							}
							if (awardApplyDetail.getBank()!= null) {
								getCell(sheet, (105+i*2), 24).setCellValue(awardApplyDetail.getBank()); // 은행명
							}
							if (awardApplyDetail.getAccount()!= null) {
								getCell(sheet, (105+i*2), 27).setCellValue(awardApplyDetail.getAccount()); // 계좌번호
							}
						}
						
					}
					
				}
			}		
			// 파일 경로 설정
			path = filePathProperties.getExcelDownload() + File.separator + "excel" + File.separator + year
					+ File.separator;

			File f = new File(path);

			if (!f.exists()) {
				f.mkdirs();
			}
			
			writeExcel(workbook, path + awardApply.getProgram().getProgramCode() + "_" +  awardApply.getProgram().getName() + "." + version);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public Resource download(FilePathProperties filePathProperties, AwardApply awardApply) throws IOException {
		try {
			Date date = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyy");
			String year = format.format(date);

			java.nio.file.Path fileSourceLocation = Paths.get(filePathProperties.getExcelDownload() + File.separator
					+ "excel" + File.separator + year + File.separator).toAbsolutePath().normalize();

			String fileName = awardApply.getProgram().getProgramCode() + "_" + awardApply.getProgram().getName()  + ".xlsx";
			Path filePath = fileSourceLocation.resolve(fileName).normalize();
			Resource resource = new UrlResource(filePath.toUri());
			LOG.debug("filepathuri : " + filePath.toUri().toString() + ", fileName : " + fileName);
			
			if (resource.exists()) {
				return resource;
			} else {
				LOG.info("파일을 찾을 수 없습니다");
				return null;

			}
		} catch (MalformedURLException e) {
			LOG.info("파일을 찾을 수 없습니다2");
			return null;

		}
	}

	// Workbook 읽어들이기
	public Workbook getWorkbook(String filename, String version) {
		try {

			FileInputStream stream = new FileInputStream(filename);
			// 표준 xls 버젼
			if ("xls".equals(version)) {
				return new HSSFWorkbook(stream);
				// 확장 xlsx 버젼
			} else if ("xlsx".equals(version)) {
				return new XSSFWorkbook(stream);
			}
			throw new NoClassDefFoundError();
		} catch (Throwable e) {
			e.printStackTrace();
			return null;
		}
	}
	
	// Sheet로 부터 Row를 취득, 생성하기
	public Row getRow(Sheet sheet, int rownum) {
		Row row = sheet.getRow(rownum);
		if (row == null) {
			row = sheet.createRow(rownum);
		}
		return row;
	}
	
	// Row로 부터 Cell를 취득, 생성하기
	public Cell getCell(Row row, int cellnum) {
		Cell cell = row.getCell(cellnum);
		if (cell == null) {
			cell = row.createCell(cellnum);
		}
		return cell;
	}
	
	public Cell getCell(Sheet sheet, int rownum, int cellnum) {
		Row row = getRow(sheet, rownum);
		return getCell(row, cellnum);
	}
	
	public void writeExcel(Workbook workbook, String filepath) {

		try (FileOutputStream stream = new FileOutputStream(filepath)) {
			workbook.write(stream);
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}
}
