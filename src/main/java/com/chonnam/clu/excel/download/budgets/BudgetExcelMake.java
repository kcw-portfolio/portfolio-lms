package com.chonnam.clu.excel.download.budgets;

import static java.util.Objects.nonNull;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HeaderFooter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.ClientAnchor.AnchorType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Footer;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.download.CommonExcelUtil;
import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadLogDto;
import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadLogDto;
import com.chonnam.clu.excel.upload.dto.ProgramUploadLogDto;
import com.chonnam.clu.excel.upload.dto.StudentUploadLogDto;
import com.chonnam.clu.excel.utils.ExcelStyle;
import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.FileUtils;

public class BudgetExcelMake {

	private final Logger LOG = LogManager.getLogger(BudgetExcelMake.class);

	// 예산-대학별 조회 excel export
	public ResponseEntity<?> downloadExcelMakingBudgetUniversity(HttpServletRequest request,
		List<Object[]> budgetProgramList, String filePath) {
		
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

			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());

			// 머지(시작행index, 끝행index, 시작열index, 끝열index)
			// sheet.addMergedRegion(new CellRangeAddress(1,11,1,1));

			// 강제 페이지 넘김----------------------------------------
			// sheet.setRowBreak(2);
			// sheet.setColumnBreak(4);
			// ---------------------------------------------------

			// merge 처리를 위한 변수
			Long annualSeq = null;
			Integer annualSeqBeforeRow = 0;
			String universityCode = null;
			Integer universityCodeBeforeRow = 0;

			String trackCode = null;
			Integer trackCodeBeforeRow = 0;

			int iRow = 0;
			int j = 0;
			if (budgetProgramList != null && budgetProgramList.size() > 0) {

				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderUniversity(workbook, sheet, row, iRow);

				iRow++;

				for (int i = 0; i < budgetProgramList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					// iRow++;

					switch (budgetProgramList.get(i)[1].toString()) {
					case "0":
						//개별 데이터
						iRow++;						
						setUniversityDataGub0(workbook, sheet, row, budgetProgramList.get(i), iRow);

						break;

					case "3":
						//트랙별 소계
						// iRow++;
						// setUniversityDataGub3(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "5":
						//대학별 소계
						iRow++;
						setUniversityDataGub5(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "7":
						//연차 소계
						iRow++;
						setUniversityDataGub7(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "9":
						//총합계
						iRow++;
						setUniversityDataGub9(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					default:
						break;
					}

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

	// 예산-대학별+트랙별 조회 excel export
	public ResponseEntity<?> downloadExcelMakingBudgetCourse(HttpServletRequest request,
			List<Object[]> budgetProgramList, String filePath) {
		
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

			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());

			// 머지(시작행index, 끝행index, 시작열index, 끝열index)
			// sheet.addMergedRegion(new CellRangeAddress(1,11,1,1));

			// 강제 페이지 넘김----------------------------------------
			// sheet.setRowBreak(2);
			// sheet.setColumnBreak(4);
			// ---------------------------------------------------

			// merge 처리를 위한 변수
			Long annualSeq = null;
			Integer annualSeqBeforeRow = 0;
			String universityCode = null;
			Integer universityCodeBeforeRow = 0;

			String trackCode = null;
			Integer trackCodeBeforeRow = 0;

			int iRow = 0;
			int j = 0;
			if (budgetProgramList != null && budgetProgramList.size() > 0) {

				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderCourse(workbook, sheet, row, iRow);

				iRow++;

				for (int i = 0; i < budgetProgramList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					// iRow++;

					switch (budgetProgramList.get(i)[1].toString()) {
					case "0":
						//개별 데이터
						iRow++;
						setCourseDataGub0(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "3":
						//트랙별 소계
						iRow++;
						setCourseDataGub3(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "5":
						//대학별 소계
						iRow++;
						setCourseDataGub5(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "7":
						//연차 소계
						iRow++;
						setCourseDataGub7(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "9":
						//총합계
						iRow++;
						setCourseDataGub9(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					default:
						break;
					}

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

	// 예산-프로그램별 조회 excel export
	public ResponseEntity<?> downloadExcelMakingBudgetProgram(HttpServletRequest request,
			List<Object[]> budgetProgramList, String filePath) {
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

			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());

			// 머지(시작행index, 끝행index, 시작열index, 끝열index)
			// sheet.addMergedRegion(new CellRangeAddress(1,11,1,1));

			// 강제 페이지 넘김----------------------------------------
			// sheet.setRowBreak(2);
			// sheet.setColumnBreak(4);
			// ---------------------------------------------------

			// merge 처리를 위한 변수
			Long annualSeq = null;
			Integer annualSeqBeforeRow = 0;
			String universityCode = null;
			Integer universityCodeBeforeRow = 0;

			String trackCode = null;
			Integer trackCodeBeforeRow = 0;

			int iRow = 0;
			int j = 0;
			if (budgetProgramList != null && budgetProgramList.size() > 0) {

				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderProgram(workbook, sheet, row, iRow);

				iRow++;

				for (int i = 0; i < budgetProgramList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					// iRow++;

					switch (budgetProgramList.get(i)[1].toString()) {
					case "0":
						//개별 데이터
						iRow++;
						setProgramDataGub0(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "3":
						//트랙별 소계
						iRow++;
						setProgramDataGub3(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "5":
						//대학별 소계
						iRow++;
						setProgramDataGub5(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "7":
						//연차 소계
						iRow++;
						setProgramDataGub7(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					case "9":
						//총합계
						iRow++;
						setProgramDataGub9(workbook, sheet, row, budgetProgramList.get(i), iRow);
						break;

					default:
						break;
					}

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
	
	// 예산 내역- 대학별 헤더 처리
	public void setExcelHeaderUniversity(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);

		// 엑셀의 셀
		XSSFCell cell = null;
		// 타이틀 생성 Start--------------------------------------
		int j = 0;
		cell = row.createCell(j);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("대학코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("예산편성액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("사용액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("잔액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("비율(%)");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		// 타이틀 생성 End--------------------------------------

	}

	// 개별 데이터 처리(gub: 0)
	public void setUniversityDataGub0(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[5].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[6].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[15].toString());
		cell.setCellStyle(bodyStyleStringLeftMiddle);

		// 예산편성액
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 사용액
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 잔액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(bodyStylePointRightMiddle);
	}

	// 트랙 소계 데이터 처리(gub : 3)
	public void setUniversityDataGub3(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		// 프로그램 비목
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 대학교 소계 데이터 처리(gub : 5)
	public void setUniversityDataGub5(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
				CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

				CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);


		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교 소계");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		// 프로그램 비목
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 연차 소계 데이터 처리(gub : 7)
	public void setUniversityDataGub7(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue("연차 소계");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		// 프로그램 비목
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 총합계 데이터 처리(gub: 9)
	public void setUniversityDataGub9(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		// 프로그램 비목
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 예산 내역- 대학+트랙별 헤더 처리
	public void setExcelHeaderCourse(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		
		// 엑셀의 셀
		XSSFCell cell = null;
		// 타이틀 생성 Start--------------------------------------
		int j = 0;
		cell = row.createCell(j);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("대학코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("트랙코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("트랙명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("예산편성액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("사용액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("잔액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("비율(%)");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		// 타이틀 생성 End--------------------------------------

	}

	// 개별 데이터 처리(gub: 0)
	public void setCourseDataGub0(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[5].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[6].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		//트랙 코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//트랙 명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 프로그램 비목
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[15].toString());
		cell.setCellStyle(bodyStyleStringLeftMiddle);

		// 예산편성액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 사용액
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 잔액
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(bodyStylePointRightMiddle);
	}

	// 트랙 소계 데이터 처리(gub : 3)
	public void setCourseDataGub3(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
				CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

				CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		//트랙 코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		//트랙 명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
				
		// 프로그램 비목
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}
	
	// 대학교 소계 데이터 처리(gub : 5)
	public void setCourseDataGub5(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		// 테이블 내용 스타일
				CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
				CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

				CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
						ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);


		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교 소계");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		//트랙 코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		//트랙 명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
				
		// 프로그램 비목
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 연차 소계 데이터 처리(gub : 7)
	public void setCourseDataGub7(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue("연차 소계");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);
		
		//트랙 코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		//트랙 명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
				
		// 프로그램 비목
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}
	
	// 총합계 데이터 처리(gub: 9)
	public void setCourseDataGub9(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);

		//트랙 코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		//트랙 명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
				
		// 프로그램 비목
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 예산편성액
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[16].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 잔액
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[20].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용비율(%)
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[21].toString()));
		cell.setCellStyle(sumBodyStylePointRightMiddle);
	}

	// 예산 내역- 프로그램 헤더 처리
	public void setExcelHeaderProgram(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);

		// 엑셀의 셀
		XSSFCell cell = null;
		// 타이틀 생성 Start--------------------------------------
		int j = 0;
		cell = row.createCell(j);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("대학코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학교명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("트랙코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("트랙명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("차수");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("예산비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("총금액");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		j = 11;
		cell = row.createCell(j);
		cell.setCellValue("사용액");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		// 타이틀 생성 End--------------------------------------

	}

	// 개별 데이터 처리(gub: 0)
	public void setProgramDataGub0(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle bodyStyleStringLeftMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleStringCenterMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle bodyStyleCurrencyRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);

		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 연차 Merge처리-----------------------------------------------
//          if(annualSeq == null) {
//          	annualSeq=Long.parseLong(objectArray[1].toString());
//          	annualSeqBeforeRow = iRow-1;
//          } else {
//          	if(objectArray[1] != null && annualSeq !=Long.parseLong(objectArray[1].toString())) {
//          		//Merge
//          		sheet.addMergedRegion(new CellRangeAddress(annualSeqBeforeRow,iRow-2,j,j));
//          		//annualSeq=Long.parseLong(objectArray[1].toString());
//          		annualSeqBeforeRow = iRow-1;
//          	}
//          }
		// --------------------------------------------------------

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[5].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 대학교 코드 Merge처리-----------------------------------------------
//          if(universityCode == null) {
//          	universityCode=objectArray[4].toString();
//          	universityCodeBeforeRow = iRow-1;
//          } else {
//          	
//          	//대학 머지 처리
//          	/*
//          	if(!universityCode.equals(objectArray[4].toString())) {
//          		//Merge
//          		sheet.addMergedRegion(new CellRangeAddress(universityCodeBeforeRow,iRow-2,j,j));                    		
//          		sheet.addMergedRegion(new CellRangeAddress(universityCodeBeforeRow,iRow-2,j+1,j+1));
//          		universityCodeBeforeRow = iRow-1;
//          	} else {
//          		
//          	}
//          	*/
//          	if(Integer.parseInt(objectArray[0].toString()) == 5) {		//gub 비교
//          		//Merge
//          		sheet.addMergedRegion(new CellRangeAddress(universityCodeBeforeRow,iRow-3,j,j));                    		
//          		sheet.addMergedRegion(new CellRangeAddress(universityCodeBeforeRow,iRow-3,j+1,j+1));
//          		universityCodeBeforeRow = iRow-1;
//          	}
//          	if(objectArray[4] != null) {
//          		universityCode=objectArray[4].toString();
//          	}
//          }
		// --------------------------------------------------------

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[6].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);
		// 트랙코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[8].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 트랙 코드 Merge처리-----------------------------------------------
//          if(trackCode == null) {
//          	trackCode=objectArray[6].toString();
//          	trackCodeBeforeRow = iRow-1;
//          } else {
//          	/*
//          	if(!trackCode.equals(objectArray[6].toString())) {
//          		//Merge
//          		sheet.addMergedRegion(new CellRangeAddress(trackCodeBeforeRow,iRow-2,j,j));                    		
//          		sheet.addMergedRegion(new CellRangeAddress(trackCodeBeforeRow,iRow-2,j+1,j+1));
//          		trackCodeBeforeRow = iRow-1;
//          	} else {
//          		
//          	}*/
//          	if(Integer.parseInt(objectArray[0].toString()) == 3) {		//gub 비교
//          		sheet.addMergedRegion(new CellRangeAddress(trackCodeBeforeRow,iRow-2,j,j));                    		
//          		sheet.addMergedRegion(new CellRangeAddress(trackCodeBeforeRow,iRow-2,j+1,j+1));
//          		trackCodeBeforeRow = iRow-1;
//          	}
//          	if(objectArray[6] != null) {                    		
//          		trackCode=objectArray[6].toString();
//          	}
//          }
		// --------------------------------------------------------

		// 트랙명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 명
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[11].toString());
		cell.setCellStyle(bodyStyleStringLeftMiddle);

		// 프로그램 코드
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue((objectArray[12] == null ? "" : objectArray[12].toString()));
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[14].toString());
		cell.setCellStyle(bodyStyleStringLeftMiddle);

		// 차수
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

				
		// 예산비목
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[18].toString());
		cell.setCellStyle(bodyStyleStringLeftMiddle);

		// 총금액
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		// 사용액
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
	}

	// 트랙 소계 데이터 처리(gub : 3)
	public void setProgramDataGub3(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.COURSE, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[5].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[6].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙코드
		j = 3;
		cell = row.createCell(j);
		// cell.setCellValue(objectArray[8].toString());
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[9].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 명
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 프로그램 코드
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 7;
		cell = row.createCell(j);
		// cell.setCellValue(objectArray[11].toString());
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 차수
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		// 예산비목
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 총금액
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
		
		// 사용액
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
	}

	// 대학교 소계 데이터 처리(gub : 5)
	public void setProgramDataGub5(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.UNIVERSITY, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		// cell.setCellValue(objectArray[5].toString());
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("대학소계");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙코드
		j = 3;
		cell = row.createCell(j);
		// cell.setCellValue(objectArray[8].toString());
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 명
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 프로그램 코드
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 차수
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		
		// 예산비목
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 총금액
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
		
		// 사용액
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
	}

	// 연차 소계 데이터 처리(gub : 7)
	public void setProgramDataGub7(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.ANNUAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		// cell.setCellValue(objectArray[5].toString());
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);
		// 트랙코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 명
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 프로그램 코드
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 차수
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		
		// 예산비목
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);
		
		// 총금액
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);

		// 사용액
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
	}

	// 총합계 데이터 처리(gub: 9)
	public void setProgramDataGub9(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Object[] objectArray,
			Integer iRow) {

		XSSFCell cell = null;
		// 테이블 내용 스타일
		CellStyle sumBodyStyleStringLeftMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_LEFT, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleStringCenterMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_STRING, ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);
		CellStyle sumBodyStyleCurrencyRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_CURRENCY, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		CellStyle sumBodyStylePointRightMiddle = ExcelStyle.getSumBodyStyle(workbook, ExcelStyle.BUDGET,
				ExcelStyle.TOTAL, ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		int j = 0;

		// 연차
		j = 0;
		cell = row.createCell(j);
		cell.setCellValue(objectArray[3].toString());
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교코드
		j = 1;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 대학교명
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);
		sheet.autoSizeColumn(j, true);
		// 트랙코드
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 트랙명
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 명
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 프로그램 코드
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		// 프로그램 비목
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 차수
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringCenterMiddle);

		
		// 예산비목
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleStringLeftMiddle);

		// 총금액
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("");
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
		
		// 사용액
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue(Double.parseDouble(objectArray[19].toString()));
		cell.setCellStyle(sumBodyStyleCurrencyRightMiddle);
	}
}
