package com.chonnam.clu.excel.download.upload;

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

public class ExcelUploadExcelMake {

	private final Logger LOG = LogManager.getLogger(ExcelUploadExcelMake.class);

	//전산화 오류목록(프로그램매핑+학생+프로그램+프로그램 학생 참여 정보) - 엑셀 다운로드
	public ResponseEntity<?> downloadExcelMakingAllUploadList(HttpServletRequest request,
			List<ProgramMappingUploadLogDto> programMappingUploadLogDtoList,
			List<StudentUploadLogDto> studentUploadLogDtoList, List<ProgramUploadLogDto> programUploadLogDtoList,
			List<ProgramApplyUploadLogDto> programApplyUploadLogDtoList, String filePath) {
		try {
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			makeProgramMappingsUploadLogSheet(programMappingUploadLogDtoList, workbook);
			makeStudentsUploadLogSheet(studentUploadLogDtoList, workbook);
			makeProgramsUploadLogSheet(programUploadLogDtoList, workbook);
			makeProgramAppliesUploadLogSheet(programApplyUploadLogDtoList, workbook);
			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}
	
	// 학생 등록 오류 excel export
	public ResponseEntity<?> downloadExcelMakingStudentUploadList(HttpServletRequest request,
			List<StudentUploadLogDto> studentUploadLogDto, String filePath) {
		try {
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			makeStudentsUploadLogSheet(studentUploadLogDto, workbook);
			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	// 프로그램 매핑 등록 오류 excel export
	public ResponseEntity<?> downloadExcelMakingProgramMappingsUploadList(HttpServletRequest request,
			List<ProgramMappingUploadLogDto> programMappingUploadLogDtoList, String filePath) {
		try {
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			makeProgramMappingsUploadLogSheet(programMappingUploadLogDtoList, workbook);
			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	// 프로그램  오류 excel export
	public ResponseEntity<?> downloadExcelMakingProgramsUploadList(HttpServletRequest request,
			List<ProgramUploadLogDto> programUploadLogDtoList, String filePath) {
		try {
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			makeProgramsUploadLogSheet(programUploadLogDtoList, workbook);
			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}

	// 프로그램  학생 참여 신청 정보 등록 오류 excel export
	public ResponseEntity<?> downloadExcelMakingProgramAppliesUploadList(HttpServletRequest request,
			List<ProgramApplyUploadLogDto> programApplyUploadLogDtoList, String filePath) {
		try {
			// 1차로 workbook을 생성
			XSSFWorkbook workbook = new XSSFWorkbook();
			// 2차는 sheet생성
			makeProgramAppliesUploadLogSheet(programApplyUploadLogDtoList, workbook);
			FileOutputStream fileoutputstream = new FileOutputStream(filePath);
			// 파일을 쓴다
			workbook.write(fileoutputstream);
			// 필수로 닫아주어야함
			fileoutputstream.close();
			// System.out.println("엑셀파일생성성공");
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			ResponseEntity<Resource> result = commonExcelUtil.getResourceResponseEntity(request, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}
	
	//프로그램 매핑 정보 오류 목록 시트 생성
	private void makeProgramMappingsUploadLogSheet(List<ProgramMappingUploadLogDto> programMappingUploadLogDtoList,
			XSSFWorkbook workbook) {
		XSSFSheet sheet = workbook.createSheet("프로그램매핑등록오류목록");
		// 엑셀의 행
		XSSFRow row = null;
		// 엑셀의 셀
		XSSFCell cell = null;
		CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
		// 임의의 DB데이터 조회
		if (programMappingUploadLogDtoList != null && programMappingUploadLogDtoList.size() > 0) {
			int iRow = 0;
			row = sheet.createRow((short) iRow);
			// 타이틀 생성 Start--------------------------------------
			int j = 0;
			cell = row.createCell(j);
			cell.setCellValue("No");
			j = 1;
			cell = row.createCell(j);
			cell.setCellValue("에러코드");
			j = 2;
			cell = row.createCell(j);
			cell.setCellValue("에러메세지");
			j = 3;
			cell = row.createCell(j);
			cell.setCellValue("프로그램 매핑 업로드 No");
			j = 4;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 No");
			j = 5;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 코드");
			j = 6;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 명칭");
			j = 7;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 과정 No");
			j = 8;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 과정 코드");
			j = 9;
			cell = row.createCell(j);
			cell.setCellValue("구 대학교 과정 명칭");
			j = 10;
			cell = row.createCell(j);
			cell.setCellValue("구 년월");
			j = 11;
			cell = row.createCell(j);
			cell.setCellValue("구 코드 순서");
			j = 12;
			cell = row.createCell(j);
			cell.setCellValue("구 기간 코드");
			j = 13;
			cell = row.createCell(j);
			cell.setCellValue("구 접수번호 기간코드 없음 - 값");
			j = 14;
			cell = row.createCell(j);
			cell.setCellValue("구 접수번호 기간코드포함 - 값");
			j = 15;
			cell = row.createCell(j);
			cell.setCellValue("구 프로그램명");
			j = 16;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램명");
			j = 17;
			cell = row.createCell(j);
			cell.setCellValue("신 대학교 No");
			j = 18;
			cell = row.createCell(j);
			cell.setCellValue("신 대학교 코드");
			j = 19;
			cell = row.createCell(j);
			cell.setCellValue("신 대학교 명칭");
			j = 20;
			cell = row.createCell(j);
			cell.setCellValue("신 과정 No");
			j = 21;
			cell = row.createCell(j);
			cell.setCellValue("신 과정 코드");
			j = 22;
			cell = row.createCell(j);
			cell.setCellValue("신 과정 명칭");
			j = 23;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램상 No");
			j = 24;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램상 코드");
			j = 25;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램상 명칭");
			j = 26;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램하 No");
			j = 27;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램하 코드");
			j = 28;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램하 명칭");
			j = 29;
			cell = row.createCell(j);
			cell.setCellValue("신 년월");
			j = 30;
			cell = row.createCell(j);
			cell.setCellValue("신 년월일");
			j = 31;
			cell = row.createCell(j);
			cell.setCellValue("신 프로그램 No");
			j = 32;
			cell = row.createCell(j);
			cell.setCellValue("신 접수순서 No");
			j = 33;
			cell = row.createCell(j);
			cell.setCellValue("신 접수번호");
			// 타이틀 생성 End--------------------------------------

			iRow++;
			// for(Map<String,Object>mapobject : list){
			for (int i = 0; i < programMappingUploadLogDtoList.size(); i++) {
				// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
				row = sheet.createRow((short) iRow);
				iRow++;
				j = 0;
				cell = row.createCell(j);
				cell.setCellValue(programMappingUploadLogDtoList.get(i).getSeq());
				j = 1;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getErrorCode() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getErrorCode()));
				}
				j = 2;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getErrorMessage() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getErrorMessage());
				}
				j = 3;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getProgramMappingUploadSeq() != null) {
					cell.setCellValue(
							commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getProgramMappingUploadSeq()));
				}
				j = 4;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldUniversitySeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getOldUniversitySeq()));
				}
				j = 5;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldUniversityCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldUniversityCode());
				}
				j = 6;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldUniversityName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldUniversityName());
				}
				j = 7;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldCourseSeq() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldCourseSeq());
				}
				j = 8;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldCourseCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldCourseCode());
				}
				j = 9;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldCourseName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldCourseName());
				}
				j = 10;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldYearMonth() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldYearMonth());
				}
				j = 11;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldNum() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldNum());
				}
				j = 12;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldPeriod() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldPeriod());
				}
				j = 13;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldProgramCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldProgramCode());
				}
				j = 14;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldProgramCodePeriod() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldProgramCodePeriod());
				}
				j = 15;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getOldProgramName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getOldProgramName());
				}
				j = 16;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewProgramName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewProgramName());
				}
				j = 17;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewUniversitySeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getNewUniversitySeq()));
				}
				j = 18;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewUniversityCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewUniversityCode());
				}
				j = 19;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewUniversityName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewUniversityName());
				}
				j = 20;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewCourseSeq() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewCourseSeq());
				}
				j = 21;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewCourseCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewCourseCode());
				}
				j = 22;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewCourseName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewCourseName());
				}
				j = 23;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewTopProgramSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getNewTopProgramSeq()));
				}
				j = 24;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewTopProgramCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewTopProgramCode());
				}
				j = 25;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewTopProgramName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewTopProgramName());
				}
				j = 26;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewBottomProgramSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getNewBottomProgramSeq()));
				}

				j = 27;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewBottomProgramCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewBottomProgramCode());
				}
				j = 28;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewBottomProgramName() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewBottomProgramName());
				}
				j = 29;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewYearMonth() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewYearMonth());
				}
				j = 30;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewYearMonthDate() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewYearMonthDate());
				}
				j = 31;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewProgramSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getNewProgramSeq()));
				}
				j = 32;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewNum() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programMappingUploadLogDtoList.get(i).getNewNum()));
				}
				j = 33;
				cell = row.createCell(j);
				if (programMappingUploadLogDtoList.get(i).getNewProgramCode() != null) {
					cell.setCellValue(programMappingUploadLogDtoList.get(i).getNewProgramCode());
				}
			}
		}
	}

	//프로그램 오류 목록 시트 생성
	private void makeProgramsUploadLogSheet(List<ProgramUploadLogDto> programUploadLogDtoList, XSSFWorkbook workbook) {
		XSSFSheet sheet = workbook.createSheet("프로그램등록오류목록");
		// 엑셀의 행
		XSSFRow row = null;
		// 엑셀의 셀
		XSSFCell cell = null;
		CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
		// 임의의 DB데이터 조회
		if (programUploadLogDtoList != null && programUploadLogDtoList.size() > 0) {
			int iRow = 0;
			row = sheet.createRow((short) iRow);
			// 타이틀 생성 Start--------------------------------------
			int j = 0;
			cell = row.createCell(j);
			cell.setCellValue("No");
			j = 1;
			cell = row.createCell(j);
			cell.setCellValue("에러코드");
			j = 2;
			cell = row.createCell(j);
			cell.setCellValue("에러메세지");
			j = 3;
			cell = row.createCell(j);
			cell.setCellValue("프로그램 업로드 No");
			j = 4;
			cell = row.createCell(j);
			cell.setCellValue("아이디");
			j = 5;
			cell = row.createCell(j);
			cell.setCellValue("한글이름");
			j = 6;
			cell = row.createCell(j);
			cell.setCellValue("영문이름");
			j = 7;
			cell = row.createCell(j);
			cell.setCellValue("구코드 기간 미포함");
			j = 8;
			cell = row.createCell(j);
			cell.setCellValue("신코드");
			j = 9;
			cell = row.createCell(j);
			cell.setCellValue("차년도 No");
			j = 10;
			cell = row.createCell(j);
			cell.setCellValue("차년도 이름");
			j = 11;
			cell = row.createCell(j);
			cell.setCellValue("대학교");
			j = 12;
			cell = row.createCell(j);
			cell.setCellValue("대학코드");
			j = 13;
			cell = row.createCell(j);
			cell.setCellValue("대학이름");
			j = 14;
			cell = row.createCell(j);
			cell.setCellValue("지원과정(트랙)");
			j = 15;
			cell = row.createCell(j);
			cell.setCellValue("지원과정(트랙) 코드");
			j = 16;
			cell = row.createCell(j);
			cell.setCellValue("지원과정(트랙) 이름");
			j = 17;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(상) ");
			j = 18;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(상) 코드");
			j = 19;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(상) 이름");
			j = 20;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(하)");
			j = 21;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(하) 코드");
			j = 22;
			cell = row.createCell(j);
			cell.setCellValue("프로그램(하) 이름");
			j = 23;
			cell = row.createCell(j);
			cell.setCellValue("접수일자");
			j = 24;
			cell = row.createCell(j);
			cell.setCellValue("접수일자별 순서");
			j = 25;
			cell = row.createCell(j);
			cell.setCellValue("접수번호");
			j = 26;
			cell = row.createCell(j);
			cell.setCellValue("접수상태");
			j = 27;
			cell = row.createCell(j);
			cell.setCellValue("재접수일자");
			j = 28;
			cell = row.createCell(j);
			cell.setCellValue("재접수일자별 순서");
			j = 29;
			cell = row.createCell(j);
			cell.setCellValue("재접수번호");
			j = 30;
			cell = row.createCell(j);
			cell.setCellValue("재접수상태");
			// 타이틀 생성 End--------------------------------------

			iRow++;
			// for(Map<String,Object>mapobject : list){
			for (int i = 0; i < programUploadLogDtoList.size(); i++) {
				// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
				row = sheet.createRow((short) iRow);
				iRow++;
				j = 0;
				cell = row.createCell(j);
				cell.setCellValue(programUploadLogDtoList.get(i).getSeq());
				j = 1;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getErrorCode() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getErrorCode()));
				}
				j = 2;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getErrorMessage() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getErrorMessage());
				}
				j = 3;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getProgramUploadSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getProgramUploadSeq()));
				}
				j = 4;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getId() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getId());
				}
				j = 5;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getName());
				}
				j = 6;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getNameEn() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getNameEn());
				}
				j = 7;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getOldProgramCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getOldProgramCode());
				}
				j = 8;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getNewProgramCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getNewProgramCode());
				}
				j = 9;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getAnnualSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getAnnualSeq()));
				}
				j = 10;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getAnnualName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getAnnualName());
				}
				j = 11;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getUniversitySeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getUniversitySeq()));
				}
				j = 12;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getUniversityCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getUniversityCode());
				}
				j = 13;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getUniversityName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getUniversityName());
				}
				j = 14;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getCourseSeq() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getCourseSeq());
				}
				j = 15;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getCourseSeq() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getCourseSeq());
				}
				j = 16;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getCourseName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getCourseName());
				}
				j = 17;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getTopProgramSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getTopProgramSeq()));
				}
				j = 18;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getTopProgramCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getTopProgramCode());
				}
				j = 19;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getTopProgramName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getTopProgramName());
				}
				j = 20;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getBottomProgramSeq() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getBottomProgramSeq()));
				}
				j = 21;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getBottomProgramCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getBottomProgramCode());
				}
				j = 22;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getBottomProgramName() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getBottomProgramName());
				}
				j = 23;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getApplyDate() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getApplyDate());
				}
				j = 24;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getApproveDate() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getApproveDate());
				}
				j = 25;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getReceiptDate() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getReceiptDate());
				}
				j = 26;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getReceiptDateSeq() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getReceiptDateSeq());
				}
				j = 27;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getProgramCode() != null) {
					cell.setCellValue(programUploadLogDtoList.get(i).getProgramCode());
				}
				j = 28;
				cell = row.createCell(j);
				if (programUploadLogDtoList.get(i).getProgramStatus() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(programUploadLogDtoList.get(i).getProgramStatus()));
				}

			}
		}
	}

	//학생 목록 시트 생성
	private void makeStudentsUploadLogSheet(List<StudentUploadLogDto> studentUploadLogDto, XSSFWorkbook workbook) {
		XSSFSheet sheet = workbook.createSheet("학생등록오류목록");
		// 엑셀의 행
		XSSFRow row = null;
		// 엑셀의 셀
		XSSFCell cell = null;
		CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
		// 임의의 DB데이터 조회
		if (studentUploadLogDto != null && studentUploadLogDto.size() > 0) {
			int iRow = 0;
			row = sheet.createRow((short) iRow);
			// 타이틀 생성 Start--------------------------------------
			int j = 0;
			cell = row.createCell(j);
			cell.setCellValue("No");

			j = 1;
			cell = row.createCell(j);
			cell.setCellValue("에러코드");

			j = 2;
			cell = row.createCell(j);
			cell.setCellValue("에러메세지");

			j = 3;
			cell = row.createCell(j);
			cell.setCellValue("아이디");
			j = 4;
			cell = row.createCell(j);
			cell.setCellValue("대학교");
			j = 5;
			cell = row.createCell(j);
			cell.setCellValue("지원과정");
			j = 6;
			cell = row.createCell(j);
			cell.setCellValue("학부/학과");
			j = 7;
			cell = row.createCell(j);
			cell.setCellValue("전공");
			j = 8;
			cell = row.createCell(j);
			cell.setCellValue("학년");
			j = 9;
			cell = row.createCell(j);
			cell.setCellValue("학번");
			j = 10;
			cell = row.createCell(j);
			cell.setCellValue("성명");
			j = 11;
			cell = row.createCell(j);
			cell.setCellValue("생년월일");
			j = 12;
			cell = row.createCell(j);
			cell.setCellValue("성별");
			j = 13;
			cell = row.createCell(j);
			cell.setCellValue("연락처");
			j = 14;
			cell = row.createCell(j);
			cell.setCellValue("이메일");
			// 타이틀 생성 End--------------------------------------

			iRow++;
			// for(Map<String,Object>mapobject : list){
			for (int i = 0; i < studentUploadLogDto.size(); i++) {
				// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
				row = sheet.createRow((short) iRow);
				iRow++;
				j = 0;
				cell = row.createCell(j);
				cell.setCellValue(studentUploadLogDto.get(i).getSeq());

				j = 1;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getErrorCode() != null) {
					cell.setCellValue(commonExcelUtil.getNullToString(studentUploadLogDto.get(i).getErrorCode()));
				}
				j = 2;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getErrorMessage() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getErrorMessage());
				}

				j = 3;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getId() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getId());
				}
				j = 4;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getUniversityName() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getUniversityName());
				}
				j = 5;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getCourseName() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getCourseName());
				}
				j = 6;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getDpartmentName() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getDpartmentName());
				}
				j = 8;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getGrade() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getGrade());
				}
				j = 9;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getStudentNo() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getStudentNo());
				}
				j = 10;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getName() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getName());
				}
				j = 11;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getRegistrationNo() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getRegistrationNo());
				}
				j = 12;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getGenderName() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getGenderName());
				}
				j = 13;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getPhone() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getPhone());
				}
				j = 14;
				cell = row.createCell(j);
				if (studentUploadLogDto.get(i).getEmail() != null) {
					cell.setCellValue(studentUploadLogDto.get(i).getEmail());
				}
			}
		}
	}
		
	//프로그램 참여 신청 정보 목록 시트 생성
	private void makeProgramAppliesUploadLogSheet(List<ProgramApplyUploadLogDto> programApplyUploadLogDtoList,
				XSSFWorkbook workbook) {
			XSSFSheet sheet = workbook.createSheet("프로그램이수등록오류목록");
			// 엑셀의 행
			XSSFRow row = null;
			// 엑셀의 셀
			XSSFCell cell = null;
			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			// 임의의 DB데이터 조회
			if (programApplyUploadLogDtoList != null && programApplyUploadLogDtoList.size() > 0) {
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				int j = 0;
				cell = row.createCell(j);
				cell.setCellValue("No");
				j = 1;
				cell = row.createCell(j);
				cell.setCellValue("에러코드");
				j = 2;
				cell = row.createCell(j);
				cell.setCellValue("에러메세지");
				j = 3;
				cell = row.createCell(j);
				cell.setCellValue("엑셀시트 원본 No");
				j = 4;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 업로드 No");
				j = 5;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 이름");
				j = 6;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 대학교 이름");
				j = 7;
				cell = row.createCell(j);
				cell.setCellValue("구 프로그램 코드");
				j = 8;
				cell = row.createCell(j);
				cell.setCellValue("신 프로그램 코드");
				j = 9;
				cell = row.createCell(j);
				cell.setCellValue("학생 정보");
				j = 10;
				cell = row.createCell(j);
				cell.setCellValue("학생 이름");
				j = 11;
				cell = row.createCell(j);
				cell.setCellValue("학생 대학교 이름");
				j = 12;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 합계수");
				// 타이틀 생성 End--------------------------------------

				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < programApplyUploadLogDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					j = 0;
					cell = row.createCell(j);
					cell.setCellValue(programApplyUploadLogDtoList.get(i).getSeq());
					j = 1;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getErrorCode() != null) {
						cell.setCellValue(commonExcelUtil.getNullToString(programApplyUploadLogDtoList.get(i).getErrorCode()));
					}
					j = 2;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getErrorMessage() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getErrorMessage());
					}
					j = 3;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getOriginalSeq() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getOriginalSeq());
					}
					j = 4;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getProgramUploadSeq() != null) {
						cell.setCellValue(commonExcelUtil.getNullToString(programApplyUploadLogDtoList.get(i).getProgramUploadSeq()));
					}
					j = 5;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getProgramName() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getProgramName());
					}
					j = 6;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getProgramUniversityName() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getProgramUniversityName());
					}
					j = 7;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getOldProgramCode() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getOldProgramCode());
					}
					j = 8;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getNewProgramCode() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getNewProgramCode());
					}
					j = 9;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getStudentUploadSeq() != null) {
						cell.setCellValue(commonExcelUtil.getNullToString(programApplyUploadLogDtoList.get(i).getStudentUploadSeq()));
					}
					j = 10;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getStudentName() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getStudentName());
					}
					j = 11;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getStudentUniversityName() != null) {
						cell.setCellValue(programApplyUploadLogDtoList.get(i).getStudentUniversityName());
					}
					j = 12;
					cell = row.createCell(j);
					if (programApplyUploadLogDtoList.get(i).getStudentProgramCount() != null) {
						cell.setCellValue(commonExcelUtil.getNullToString(programApplyUploadLogDtoList.get(i).getStudentProgramCount()));
					}
				}
			}
		}

	
}
