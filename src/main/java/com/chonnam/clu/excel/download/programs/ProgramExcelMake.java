package com.chonnam.clu.excel.download.programs;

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
import java.util.HashMap;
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
import org.apache.poi.ss.util.CellRangeAddress;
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
import com.chonnam.clu.program.views.dto.ProgramAllSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramAwardSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramReportAwardSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramViewDto;
import com.chonnam.clu.utils.FileUtils;

public class ProgramExcelMake {

	private final Logger LOG = LogManager.getLogger(ProgramExcelMake.class);

	// program_award_summary_view field index
	final int SUMMARY_VIEW_GUB = 0;						//구분
	final int SUMMARY_VIEW_NO = 1;						//No
	final int SUMMARY_VIEW_ANNUAL = 2;					//연차
	final int SUMMARY_VIEW_UNIVERSITY = 3;				//대학교
	final int SUMMARY_VIEW_COURSE = 4;					//트랙
	final int SUMMARY_VIEW_TOP_AND_BOTTOM = 5;			//프로그램분류
	final int SUMMARY_VIEW_RECEIPT_DATE_SEQ = 6;		//호
	final int SUMMARY_VIEW_PROGRAM_BUSINESS_NAME = 7;	//단위사업
	final int SUMMARY_VIEW_PROGRAM_CLASSIFICATION = 8;	//분류
	final int SUMMARY_VIEW_PERIOD = 9;					//일시
	final int SUMMARY_VIEW_BOTTOM = 10;					//유형
	final int SUMMARY_VIEW_RPOGRAM_BUDGET_NAME = 11;	//프로그램비목
	final int SUMMARY_VIEW_PROGRAM_CODE = 12;			//프로그램코드
	final int SUMMARY_VIEW_PROGRAM_NAME = 13;			//프로그램명
	final int SUMMARY_VIEW_MEMBER_COUNT = 14;			//신청학생(정원)
	final int SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT = 15;	//신청예산
	final int SUMMARY_VIEW_PROGRAM_STATUS_NAME = 16;	//상태
	final int SUMMARY_VIEW_REPORT_TYPE_NAME = 17;		//내용
	final int SUMMARY_VIEW_TOTAL_COUNT = 18;			//참여학생
	final int SUMMARY_VIEW_BUDGET_NAME = 19;			//예산비목
	final int SUMMARY_VIEW_AMOUNT = 20;					//금액
	final int SUMMARY_VIEW_TOTAL_AMOUNT = 21;			//사용예산
	final int SUMMARY_VIEW_RELATION_NAME = 22;			//협력기간/산업체
	final int SUMMARY_VIEW_COOPERATION_NAME = 23;		//기관역할
	final int SUMMARY_VIEW_PROGRAM_CONTENT = 24;		//프로그램 결과 및 요약
	final int SUMMARY_VIEW_STATISFACTION_COUNT = 25;	//만족도
	final int SUMMARY_VIEW_PROGRAM_REVIEW_COUNT = 26;	//활동수기
	final int SUMMARY_VIEW_DATA = 27;					//자료
	
	//Merge 구분
	final int PROGRAM_CODE = 0;					//프로그램 코드별
	final int CLASSIFICATION = 1;				//프로그램 코드 + Classification 별
	final int DEGREE = 2;						//프로그램 코드 + Classification + 보고서 종류 별
	
	//프로그램코드 관련 Merge 대상 column
	final Integer[] programIndex = {SUMMARY_VIEW_NO, SUMMARY_VIEW_ANNUAL,SUMMARY_VIEW_UNIVERSITY,SUMMARY_VIEW_COURSE,
			SUMMARY_VIEW_TOP_AND_BOTTOM,SUMMARY_VIEW_RECEIPT_DATE_SEQ,SUMMARY_VIEW_PROGRAM_BUSINESS_NAME,
			SUMMARY_VIEW_PROGRAM_CLASSIFICATION,SUMMARY_VIEW_PERIOD,SUMMARY_VIEW_BOTTOM,
			SUMMARY_VIEW_RPOGRAM_BUDGET_NAME,SUMMARY_VIEW_PROGRAM_CODE,SUMMARY_VIEW_PROGRAM_NAME, 
			SUMMARY_VIEW_MEMBER_COUNT, SUMMARY_VIEW_RELATION_NAME, SUMMARY_VIEW_COOPERATION_NAME,
			SUMMARY_VIEW_STATISFACTION_COUNT, SUMMARY_VIEW_PROGRAM_REVIEW_COUNT}; 
	
	final Integer[] classificationIndex = {SUMMARY_VIEW_GUB, SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, SUMMARY_VIEW_PROGRAM_STATUS_NAME, SUMMARY_VIEW_TOTAL_COUNT};
	
	final Integer[] degreeIndex = {SUMMARY_VIEW_REPORT_TYPE_NAME, SUMMARY_VIEW_TOTAL_AMOUNT, SUMMARY_VIEW_PROGRAM_CONTENT, SUMMARY_VIEW_DATA};
	
	final Integer[] receiptHiddenIndex = {SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, SUMMARY_VIEW_BUDGET_NAME, SUMMARY_VIEW_AMOUNT, SUMMARY_VIEW_TOTAL_AMOUNT};
				
	final String STUDENT_PRINT_EXCEL_FILE = "student_basic_template_v1.3";
	final String CERTIFICATE_FILE = "Certificate.xlsx";

	// 프로그램 목록 excel export-프로그램 조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingProgramList(HttpServletRequest request, List<ProgramDto> programDtoList,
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

			if (programDtoList != null && programDtoList.size() > 0) {
				CellStyle cellStyle = workbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				int j = 0;
				cell = row.createCell(j);
				cell.setCellValue("No");
				cell.setCellStyle(cellStyle);
				j = 1;
				cell = row.createCell(j);
				cell.setCellValue("연차");
				cell.setCellStyle(cellStyle);
				j = 2;
				cell = row.createCell(j);
				cell.setCellValue("대학교");
				cell.setCellStyle(cellStyle);
				j = 3;
				cell = row.createCell(j);
				cell.setCellValue("트랙");
				cell.setCellStyle(cellStyle);
				j = 4;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 코드");
				cell.setCellStyle(cellStyle);
				j = 5;
				cell = row.createCell(j);
				cell.setCellValue("프로그램");
				cell.setCellStyle(cellStyle);
				j = 6;
				cell = row.createCell(j);
				cell.setCellValue("사전모집 기간");
				cell.setCellStyle(cellStyle);
				j = 7;
				cell = row.createCell(j);
				cell.setCellValue("프로그램 기간");
				cell.setCellStyle(cellStyle);
				j = 8;
				cell = row.createCell(j);
				cell.setCellValue("개설상태");
				cell.setCellStyle(cellStyle);
				j = 9;
				cell = row.createCell(j);
				cell.setCellValue("변경상태");
				cell.setCellStyle(cellStyle);
				j = 10;
				cell = row.createCell(j);
				cell.setCellValue("등록자");
				cell.setCellStyle(cellStyle);
				j = 11;
				cell = row.createCell(j);
				cell.setCellValue("개설 승인/미승인자");
				cell.setCellStyle(cellStyle);
				j = 12;
				cell = row.createCell(j);
				cell.setCellValue("개설 접수/반려자");
				cell.setCellStyle(cellStyle);
				j = 13;
				cell = row.createCell(j);
				cell.setCellValue("취소 승인/미승인자");
				cell.setCellStyle(cellStyle);
				j = 14;
				cell = row.createCell(j);
				cell.setCellValue("취소 접수/반려자");
				cell.setCellStyle(cellStyle);

				// 타이틀 생성 End--------------------------------------

				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < programDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					// 번호
					j = 0;
					cell = row.createCell(j);
					cell.setCellValue(programDtoList.get(i).getSeq());
					cell.setCellStyle(cellStyle);
					// 연차
					j = 1;
					cell = row.createCell(j);
					if (programDtoList.get(i).getAnnual() != null) {
						cell.setCellValue(programDtoList.get(i).getAnnual().getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					// 대학교
					j = 2;
					cell = row.createCell(j);
					if (programDtoList.get(i).getUniversity() != null) {
						University university = programDtoList.get(i).getUniversity();
						cell.setCellValue(university.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					// 트랙
					j = 3;
					cell = row.createCell(j);
					if (programDtoList.get(i).getDepartment() != null
							&& programDtoList.get(i).getDepartment().getCourse() != null
							&& programDtoList.get(i).getDepartment().getCourse().getName() != null) {
						Course course = programDtoList.get(i).getDepartment().getCourse();
						cell.setCellValue(course.getName());
						cell.setCellStyle(cellStyle);
					} else if (programDtoList.get(i).getCourseName() != null) {
						cell.setCellValue(programDtoList.get(i).getCourseName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}

					// 프로그램 코드
					j = 4;
					cell = row.createCell(j);
					if (programDtoList.get(i).getProgramCode() != null) {
						cell.setCellValue(programDtoList.get(i).getProgramCode());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					// 프로그램 명
					j = 5;
					cell = row.createCell(j);
					if (programDtoList.get(i).getName() != null) {
						cell.setCellValue(programDtoList.get(i).getName());
					} else {
						cell.setCellValue("-");
					}
					// 사전모집기간
					j = 6;
					cell = row.createCell(j);
					if (programDtoList.get(i).getRecruitStartDate() != null
							&& programDtoList.get(i).getRecruitEndDate() != null) {
						cell.setCellValue(programDtoList.get(i).getRecruitStartDate() + " ~ "
								+ programDtoList.get(i).getRecruitEndDate());
					} else {
						cell.setCellValue("-");
					}
					// 프로그램 기간
					j = 7;
					cell = row.createCell(j);
					if (programDtoList.get(i).getScheduleStartDate() != null
							&& programDtoList.get(i).getScheduleEndDate() != null) {
						String start = programDtoList.get(i).getScheduleStartDate().toString().split(" ")[0];
						String end = programDtoList.get(i).getScheduleEndDate().toString().split(" ")[0];
						cell.setCellValue(start + " ~ " + end);
					} else {
						cell.setCellValue("-");
					}
					// 개설상태
					j = 8;
					cell = row.createCell(j);
					if (programDtoList.get(i).getProgramStatusName() != null) {
						cell.setCellValue(programDtoList.get(i).getProgramStatusName());
						cell.setCellStyle(cellStyle);
					}
					/*
					 * j = 9; // 등록 일자 cell = row.createCell(j);
					 * if(programDtoList.get(i).getInserted() != null) { String transDate =
					 * programDtoList.get(i).getInserted().toString().split(" ")[0];
					 * cell.setCellValue(transDate); } else { cell.setCellValue("-"); }
					 */
					// 변경상태
					j = 9;
					cell = row.createCell(j);

					j = 10; // 등록자
					cell = row.createCell(j);
					if (programDtoList.get(i).getStaff() != null) {
						Staff staff = programDtoList.get(i).getStaff();
						cell.setCellValue(staff.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					j = 11; // 개설 승인 / 미승인자
					cell = row.createCell(j);
					if (programDtoList.get(i).getApproveStaff() != null) {
						Staff approveStaff = programDtoList.get(i).getApproveStaff();
						cell.setCellValue(approveStaff.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					j = 12; // 개설 접수 / 반려자
					cell = row.createCell(j);
					if (programDtoList.get(i).getReceiptStaff() != null) {
						Staff receiptStaff = programDtoList.get(i).getReceiptStaff();
						cell.setCellValue(receiptStaff.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					j = 13; // 취소 승인 / 미승인자
					cell = row.createCell(j);
					if (programDtoList.get(i).getCancelApproveStaff() != null) {
						Staff receiptStaff = programDtoList.get(i).getCancelApproveStaff();
						cell.setCellValue(receiptStaff.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
					j = 14; // 취소 접수 / 반려자
					cell = row.createCell(j);
					if (programDtoList.get(i).getCancelReceiptStaff() != null) {
						Staff receiptStaff = programDtoList.get(i).getCancelReceiptStaff();
						cell.setCellValue(receiptStaff.getName());
						cell.setCellStyle(cellStyle);
					} else {
						cell.setCellValue("-");
						cell.setCellStyle(cellStyle);
					}
				}
			}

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

	// 학생 트랙 지원서 엑셀 출력
	public void printExcelMaking(FilePathProperties filePathProperties, Student stu, String[] arr) {

		try {

//			int lastRow = 0;
//			int lastColumn = 0;

			Date date = new Date();
			SimpleDateFormat format1 = new SimpleDateFormat("yyyyMMdd");
			SimpleDateFormat format4 = new SimpleDateFormat("yyyy-MM-dd");
			String year = format1.format(date).substring(0, 4);
			String acceptDate = null;
			String birthDate = null;
			String genderNum = null;
			String survey = null;

			String path = null;
			String version = "xlsx";
			// Workbook 취득.
			Workbook workbook = getWorkbook(
					filePathProperties.getForms() + File.separator + STUDENT_PRINT_EXCEL_FILE + ".xlsx", version);

			CellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
			cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

			// Workbook안에 시트 취득
			Sheet sheet = workbook.getSheetAt(0);
			// Sheet에서 셀 취득 후 데이터 설정

			List<List<String>> ret = new ArrayList();//

			// 고정부분 시작
			getCell(sheet, 6, 5).setCellValue(stu.getName()); // 성명
			if (stu.getGenderName() != null) {
				getCell(sheet, 6, 23).setCellValue(stu.getGenderName()); // 성별
			}

			// 증명사진
			// 증명사진 없는 경우 예외 처리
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
				anchor1.setCol1(34);
				anchor1.setCol2(42);
				anchor1.setRow1(7);
				anchor1.setRow2(21);

				// 이미지 그리기
				anchor1.setAnchorType(AnchorType.MOVE_DONT_RESIZE);

				// 증명사진 없는 경우 예외 처리
				Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
				// 이미지 사이즈 비율 설정
				// pict1.resize();

			}
			// 생년월일
			birthDate = stu.getRegistrationNo();
			getCell(sheet, 10, 5).setCellValue(birthDate.substring(0, 1));
			getCell(sheet, 10, 7).setCellValue(birthDate.substring(1, 2));
			getCell(sheet, 10, 9).setCellValue(birthDate.substring(2, 3));
			getCell(sheet, 10, 11).setCellValue(birthDate.substring(3, 4));
			getCell(sheet, 10, 13).setCellValue(birthDate.substring(4, 5));
			getCell(sheet, 10, 15).setCellValue(birthDate.substring(5, 6));
			// getCell(sheet, 10, 19).setCellValue(birthDate.substring(7, 8));
			getCell(sheet, 14, 5).setCellValue(stu.getCourse().getName());// 지원과정

			if (stu.getMilitary() != null) {
				if ("0".equals(stu.getMilitary().toString())) {
					getCell(sheet, 19, 10).setCellValue("[ v ]");// 군필
				} else if ("1".equals(stu.getMilitary().toString())) {
					getCell(sheet, 19, 16).setCellValue("[ v ]");// 미필
				} else if ("2".equals(stu.getMilitary().toString())) {
					getCell(sheet, 19, 22).setCellValue("[ v ]");// 면제
				} else {
					getCell(sheet, 19, 29).setCellValue("[ v ]");// 해당없음
				}
			}
			getCell(sheet, 22, 2).setCellValue(stu.getAddress() + " " + stu.getAddressDetail());// 주소
			getCell(sheet, 25, 2).setCellValue(stu.getEmail());// email
			getCell(sheet, 28, 2).setCellValue(stu.getPhone());// phone

			// 학부/학과
			if (stu.getDepartment() != null) {
				getCell(sheet, 34, 9).setCellValue(stu.getDepartment().getName());

				// 대학
				if (stu.getDepartment().getUniversity() != null) {
					getCell(sheet, 31, 9).setCellValue(stu.getDepartment().getUniversity().getName());// 대학교
				} else {
					// 대학교-텍스트 출력
					getCell(sheet, 31, 9).setCellValue(stu.getUniversityName());
				}

			} else {
				// 학부/학과-텍스트 출력
				getCell(sheet, 34, 9).setCellValue(stu.getDepartmentName());
			}

			// 전공
			if (stu.getMajorName() != null) {
				getCell(sheet, 37, 9).setCellValue(stu.getMajorName());
			}

			getCell(sheet, 40, 9).setCellValue(stu.getStudentNo());// 학번
			getCell(sheet, 43, 9).setCellValue(stu.getGrade());// 학년
			getCell(sheet, 34, 23).setCellValue(stu.getEmploymentName());// 희망 취업처
			// 고정부분 끝

//			//이동 부분시작
			/*
			 * if (stu.getStudentCertificates().size() != 0) { for (int i = 0; i < 3; i++) {
			 * acceptDate =
			 * format4.format(stu.getStudentCertificates().get(i).getAcceptDate());
			 * getCell(sheet, 49 + (3 * i), 5)
			 * .setCellValue(stu.getStudentCertificates().get(i).getQualifyingName());//
			 * 자격종목 getCell(sheet, 49 + (3 * i), 17).setCellValue(acceptDate);// 취득일자
			 * getCell(sheet, 49 + (3 * i),
			 * 23).setCellValue(stu.getStudentCertificates().get(i).getIssuer());// 발급처
			 * getCell(sheet, 49 + (3 * i),
			 * 35).setCellValue(stu.getStudentCertificates().get(i).getGrade());// 등급 } }
			 */
			// 오류 슈정
			/*
			 * if (stu.getStudentSurveyDetails().size() != 0) { int ind = 0; for (int j = 0;
			 * j < stu.getStudentSurveyDetails().size(); j++) { ind =
			 * stu.getStudentSurveyDetails().get(j).getSurveyDetail().getSeq().intValue() -
			 * 1; survey = (stu.getStudentSurveyDetails().get(j).getValue() == 1) ? "[ v ]"
			 * : "[   ]"; getCell(sheet, 61 + ind, 13).setCellValue(survey); } }
			 */

			if (stu.getComment() != null && !"".equals(stu.getComment())) {
				getCell(sheet, 76, 5).setCellValue("[ v ]");// 기타의견
				getCell(sheet, 76, 6).setCellValue(stu.getComment()); // 기타의견내용
			}

			// 이동 부분 끝

			// 아랫부분
			// 가입일자
			Date insertedDate = new Date(); // 기본 날짜 현재일 셋팅
//			if(stu.getInserted()!=null) {
//				insertedDate = stu.getInserted();
//			}
			String insertedDateStr = new SimpleDateFormat("yyyyMMdd").format(insertedDate);
			getCell(sheet, 86, 10).setCellValue(insertedDateStr.substring(0, 4));// 년
			getCell(sheet, 86, 16).setCellValue(insertedDateStr.substring(4, 6));// 월
			getCell(sheet, 86, 22).setCellValue(insertedDateStr.substring(6, 8));// 일

			getCell(sheet, 90, 16).setCellValue(stu.getName());// 이름

			// 개인정보 수집 이용 동의서
			// 정보 동의일
			Date agreementDate = new Date(); // 기본 날짜 현재일 셋팅
			if (stu.getAgreementDate() != null) {
				agreementDate = stu.getAgreementDate();
			}
			String agreementDateStr = new SimpleDateFormat("yyyyMMdd").format(agreementDate);
			getCell(sheet, 184, 10).setCellValue(agreementDateStr.substring(0, 4));// 년
			getCell(sheet, 184, 16).setCellValue(agreementDateStr.substring(4, 6));// 월
			getCell(sheet, 184, 22).setCellValue(agreementDateStr.substring(6, 8));// 일
			getCell(sheet, 193, 24).setCellValue(stu.getName());// 이름

			// 사인넣기
			// 사인 이미지 없는 경우 예외 처리
			if (arr[1] != null) {
				InputStream inputStream2 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
						+ "sign" + File.separator + year + File.separator + arr[1]);
				byte[] bytes2 = IOUtils.toByteArray(inputStream2);
				int pictureIdx2 = workbook.addPicture(bytes2, Workbook.PICTURE_TYPE_JPEG);
				inputStream2.close();
				CreationHelper helper2 = workbook.getCreationHelper();
				Drawing drawing2 = sheet.createDrawingPatriarch();
				ClientAnchor anchor2 = helper2.createClientAnchor();

				// 이미지를 출력할 CELL 위치 선정
				anchor2.setCol1(23);
				anchor2.setCol2(34);
				anchor2.setRow1(88);
				anchor2.setRow2(94);

				// 이미지 그리기
				Picture pict2 = drawing2.createPicture(anchor2, pictureIdx2);

				// 이미지 사이즈 비율 설정
				// pict2.resize();

				// 개인정보 수집 이용 동의서 사인 넣기
				InputStream inputStream3 = new FileInputStream(filePathProperties.getExcelDownload() + File.separator
						+ "sign" + File.separator + year + File.separator + arr[1]);
				byte[] bytes3 = IOUtils.toByteArray(inputStream3);
				int pictureIdx3 = workbook.addPicture(bytes3, Workbook.PICTURE_TYPE_JPEG);
				inputStream3.close();
				CreationHelper helper3 = workbook.getCreationHelper();
				Drawing drawing3 = sheet.createDrawingPatriarch();
				ClientAnchor anchor3 = helper2.createClientAnchor();

				// 이미지를 출력할 CELL 위치 선정
				anchor3.setCol1(30);
				anchor3.setCol2(42);
				anchor3.setRow1(191);
				anchor3.setRow2(197);

				// 이미지 그리기
				Picture pict3 = drawing3.createPicture(anchor3, pictureIdx3);

				// 이미지 사이즈 비율 설정
				// pict3.resize();
			}
//			// 함수값 재 설정
//			for (int i = 1; i <= 12; i++) {
//				getCell(sheet, i, 1).setCellFormula(String.format("AVERAGE(C%d:D%d)", i + 1, i + 1));
//			}

			// 파일 경로 설정
			path = filePathProperties.getExcelDownload() + File.separator + "excel" + File.separator + year
					+ File.separator;

			File f = new File(path);

			if (!f.exists()) {
				f.mkdirs();
			}

			writeExcel(workbook, path + stu.getStudentNo() + "_" + stu.getName() + "." + version);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// 학생 목록 excel export-학생 조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingStudentList(HttpServletRequest request, List<StudentDto> studentDtoList,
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

			// 임의의 DB데이터 조회
			if (studentDtoList != null && studentDtoList.size() > 0) {
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				int j = 0;
				cell = row.createCell(j);
				cell.setCellValue("번호");
				j = 1;
				cell = row.createCell(j);
				cell.setCellValue("대학교");

				j = 2;
				cell = row.createCell(j);
				cell.setCellValue("트랙");

				j = 3;
				cell = row.createCell(j);
				cell.setCellValue("학부/학과");

				j = 4;
				/*
				 * cell = row.createCell(j); cell.setCellValue("전공");
				 */
				cell = row.createCell(j);
				cell.setCellValue("이름");

				j = 5;
				cell = row.createCell(j);
				cell.setCellValue("학번");
				j = 6;
				cell = row.createCell(j);
				cell.setCellValue("학년");
				j = 7;
				cell = row.createCell(j);
				cell.setCellValue("생년월일");
				j = 8;
				cell = row.createCell(j);
				cell.setCellValue("성별");
				j = 9;
				cell = row.createCell(j);
				cell.setCellValue("이메일");
				j = 10;
				cell = row.createCell(j);
				cell.setCellValue("연락처");
				j = 11;
				cell = row.createCell(j);
				cell.setCellValue("아이디");
				j = 12;
				cell = row.createCell(j);
				cell.setCellValue("참여희망프로그램");
				j = 13;
				cell = row.createCell(j);
				cell.setCellValue("희망취업처");
				j = 14;
				cell = row.createCell(j);
				cell.setCellValue("희망취업 상세");
				j = 15;
				cell = row.createCell(j);
				cell.setCellValue("인증여부");
				j = 16;
				cell = row.createCell(j);
				cell.setCellValue("동의여부");
				// 타이틀 생성 End--------------------------------------

				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < studentDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;

					// 번호
					j = 0;
					cell = row.createCell(j);
					cell.setCellValue(studentDtoList.get(i).getSeq());

					// 대학교
					j = 1;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getDepartment() != null
							&& studentDtoList.get(i).getDepartment().getUniversity() != null) {

						University university = studentDtoList.get(i).getDepartment().getUniversity();
						cell.setCellValue(university.getName());
					} else {
						cell.setCellValue(studentDtoList.get(i).getUniversityName());
					}
					// 트랙
					j = 2;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getCourse() != null) {
						cell.setCellValue(studentDtoList.get(i).getCourse().getName());
					}

					// 학부/학과
					j = 3;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getDepartment() != null) {

						Department department = studentDtoList.get(i).getDepartment();
						cell.setCellValue(department.getName());
					} else {
						cell.setCellValue(studentDtoList.get(i).getDepartmentName());
					}

					// 전공
					/*
					 * j = 4; if (studentDtoList.get(i).getMajorName() != null) {
					 * cell.setCellValue(studentDtoList.get(i).getMajorName()); }
					 */
					// 이름
					j = 4;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getName() != null) {
						cell.setCellValue(studentDtoList.get(i).getName());
					}
					// 학번
					j = 5;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getStudentNo() != null) {
						cell.setCellValue(studentDtoList.get(i).getStudentNo());
					}
					// 학년
					j = 6;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getGrade() != null) {
						cell.setCellValue(studentDtoList.get(i).getGrade());
					}
					// 생년월일
					j = 7;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getRegistrationNo() != null) {
						cell.setCellValue(studentDtoList.get(i).getRegistrationNo());
					}
					// 성별
					j = 8;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getGender() != null && studentDtoList.get(i).getGenderName() != null) {
						cell.setCellValue(studentDtoList.get(i).getGenderName());
					}
					// 이메일
					j = 9;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getEmail() != null) {
						cell.setCellValue(studentDtoList.get(i).getEmail());
					}
					// 연락처
					j = 10;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getPhone() != null) {
						cell.setCellValue(studentDtoList.get(i).getPhone());
					}
					// 아이디
					j = 11;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getId() != null) {
						cell.setCellValue(studentDtoList.get(i).getId());
					}
					// 참여희망프로그램목록
					j = 12;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getStudentHopeProgramList() != null) {
						cell.setCellValue(studentDtoList.get(i).getStudentHopeProgramList());
					}

					// 희망취업처
					j = 13;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getEmployment() != null
							&& studentDtoList.get(i).getEmployment().getName() != null) {
						cell.setCellValue(studentDtoList.get(i).getEmployment().getName());
					}
					// 희망취업 상세
					j = 14;
					cell = row.createCell(j);
					if (studentDtoList.get(i).getEmploymentName() != null) {
						cell.setCellValue(studentDtoList.get(i).getEmploymentName());
					}
					// 인증여부
					j = 15;
					cell = row.createCell(j);
					// 인증 명칭으로 처리
					if (studentDtoList.get(i).getCertificationStatusName() != null) {
						cell.setCellValue(studentDtoList.get(i).getCertificationStatusName());
					}
					// 인증 코드로 처리
					/*
					 * String certificationStatusName = "미인증";
					 * if(studentDtoList.get(i).getCertificationStatus() != null) {
					 * if(studentDtoList.get(i).getCertificationStatus() >= 1) {
					 * certificationStatusName ="인증"; } cell.setCellValue(certificationStatusName);
					 * }
					 */
					// 동의여부
					j = 16;
					cell = row.createCell(j);
					String agreementName = "-";
					if (studentDtoList.get(i).getAgreement() != null) {
						if (studentDtoList.get(i).getAgreement() == 1) {
							agreementName = "동의";
						}
						cell.setCellValue(agreementName);
					}

				}
			}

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

	// 연락처 목록 목록 excel export-연락망 조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingStaffContactList(HttpServletRequest request,
			List<StaffContactDto> staffContactDtoList, String filePath) {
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
			if (staffContactDtoList != null && staffContactDtoList.size() > 0) {
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				setExcelHeaderStaffContactDefault(workbook, sheet, row, iRow);
				// 타이틀 생성 End--------------------------------------
				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < staffContactDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyStaffContactDefault(workbook, sheet, row, staffContactDtoList.get(i), iRow);					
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

	// 프로그램 총괄 관리 목록 장학금 summary excel export
	public ResponseEntity<?> downloadExcelMakingProgramAwardSummaryViewList(HttpServletRequest request, List<ProgramAwardSummaryViewDto> programAwardSummaryViewDtoList,
			String filePath, String viewType) {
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
			
			
			//엑셀 셀 Merge를 위한 List HashMap 객체
			List<HashMap<String, Integer>> mergeMapList = new ArrayList<HashMap<String, Integer>>();
			HashMap<String, Integer> mergeHashMap = null;
			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());
				
			int iRow = 0;
			int programStartRow = 0;
			int classificationStartRow = 0;
			int degreeStartRow = 0;
			Long programNo =1L;
			//String programCode = "";
			Integer classification = -1;
			Integer degree = -1;
			Long porgramSeq = -1L;
			
			String key ="";
			if (programAwardSummaryViewDtoList != null && programAwardSummaryViewDtoList.size() > 0) {
				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderProgramAwardSummayView( workbook, sheet, row, iRow, viewType );

				iRow++;		//1부터 시작
				ProgramAwardSummaryViewDto dto = null;
				ProgramAwardSummaryViewDto reportDto = null;
				programStartRow = iRow;
				classificationStartRow = iRow;
				degreeStartRow =iRow;
				for (int i = 0; i < programAwardSummaryViewDtoList.size(); i++) {
					dto = programAwardSummaryViewDtoList.get(i);
					//장학금도 표시함
					/*
					if("receipt".equals(viewType) && dto.getClassification() == 1 ){
						continue;
					}
					*/
					
					//key 생성 비교 Merge 되는 부분 비교 시작--------------------------------------------------------
					LOG.debug("programStartRow : " + programStartRow + ", classificationStartRow : " + classificationStartRow + ", degreeStartRow : " + degreeStartRow + ", iRow : " + iRow + ", key : " + key + ",  dto key :  " + dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree());
					if(key != null && !"".equals(key) && !key.equals(dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree())) {
						
						if(porgramSeq !=dto.getProgramSeq() || classification !=  dto.getClassification() || degree !=  dto.getDegree()) {
							
							if(degree !=  dto.getDegree()) {								
								if(iRow - degreeStartRow > 1) {							
									LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
								}	
								degreeStartRow =iRow;	
							}
							
							if(porgramSeq !=dto.getProgramSeq()){							
															
								if(iRow - classificationStartRow > 1) {							
									LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
								}	
								classificationStartRow = iRow;
								
								if(degree !=  dto.getDegree()) {								
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}	
								}
								degreeStartRow =iRow;
								
							} else {
								if(classification !=  dto.getClassification()) {							
									if(iRow - classificationStartRow > 1) {							
										LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
									}	
									classificationStartRow = iRow;
									
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}
									degreeStartRow =iRow;
								}
							}							
							
							if(porgramSeq !=dto.getProgramSeq()) {							
								if(iRow - programStartRow > 1) {							
									LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
								}
								programStartRow = iRow;
								dto.setNo(programNo);
								programNo++;
							}
						}						
						key = "";
						//programCode ="";
						porgramSeq = -1L;
						classification=-1;
						degree=-1;
					}					
					if(key == null || "".equals(key)) {
						//programStartRow = iRow;
						//classificationStartRow = iRow;
						//degreeStartRow =iRow;
						dto.setNo(programNo);
						//programNo++;
						porgramSeq = dto.getProgramSeq();
						//programCode = dto.getProgramCode();
						classification=dto.getClassification();
						degree=dto.getDegree();
						key = dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree();
					}					
					//key 생성 비교 Merge 되는 부분 비교 끝--------------------------------------------------------
					row = sheet.createRow((short) iRow);					
					iRow++;
					classification = dto.getClassification();
					setProgramAwardSummayView(workbook, sheet, row, dto, iRow, viewType);
				}
				//마지막 부분 merge 처리 시작----------------------------------------
				if(iRow - degreeStartRow > 1) {							
					LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
				}	
				if(iRow - classificationStartRow > 1) {							
					LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
				}	
				if(iRow - programStartRow > 1) {							
					LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
				}
				//마지막 부분 merge 처리 끝----------------------------------------

			}
			
			//cell merge
			ExcelStyle.setExcelMerge(sheet, mergeMapList);
			//final Integer[] receiptHiddenIndex = {SUMMARY_VIEW_REPORT_TYPE_NAME, SUMMARY_VIEW_BUDGET_NAME, SUMMARY_VIEW_AMOUNT, SUMMARY_VIEW_TOTAL_AMOUNT};
			
			//셀 숨김 처리
			//setHiddeColumns(sheet, viewType);
			/*
			sheet.setColumnHidden(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_BUDGET_NAME, true);
			sheet.setColumnHidden(SUMMARY_VIEW_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_TOTAL_AMOUNT, true);
			*/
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


	// 프로그램 총괄 관리 목록 보고서 summary, 장학금 summary excel export
	public ResponseEntity<?> downloadExcelMakingProgramReportAwardSummaryViewList(HttpServletRequest request, List<ProgramReportAwardSummaryViewDto> programReportAwardSummaryViewDtoList,
			String filePath, String viewType) {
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
			
			
			//엑셀 셀 Merge를 위한 List HashMap 객체
			List<HashMap<String, Integer>> mergeMapList = new ArrayList<HashMap<String, Integer>>();
			HashMap<String, Integer> mergeHashMap = null;
			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());
				
			int iRow = 0;
			int programStartRow = 0;
			int classificationStartRow = 0;
			int degreeStartRow = 0;
			Long programNo =1L;
			//String programCode = "";
			Integer classification = -1;
			Integer degree = -1;
			Long porgramSeq = -1L;
			
			String key ="";
			if (programReportAwardSummaryViewDtoList != null && programReportAwardSummaryViewDtoList.size() > 0) {
				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderProgramReportAwardSummayView( workbook, sheet, row, iRow, viewType );

				iRow++;		//1부터 시작
				ProgramReportAwardSummaryViewDto dto = null;
				ProgramReportAwardSummaryViewDto reportDto = null;
				programStartRow = iRow;
				classificationStartRow = iRow;
				degreeStartRow =iRow;
				for (int i = 0; i < programReportAwardSummaryViewDtoList.size(); i++) {
					dto = programReportAwardSummaryViewDtoList.get(i);
					//장학금도 표시함
					/*
					if("receipt".equals(viewType) && dto.getClassification() == 1 ){
						continue;
					}
					*/
					
					//key 생성 비교 Merge 되는 부분 비교 시작--------------------------------------------------------
					LOG.debug("programStartRow : " + programStartRow + ", classificationStartRow : " + classificationStartRow + ", degreeStartRow : " + degreeStartRow + ", iRow : " + iRow + ", key : " + key + ",  dto key :  " + dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree());
					if(key != null && !"".equals(key) && !key.equals(dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree())) {
						
						if(porgramSeq !=dto.getProgramSeq() || classification !=  dto.getClassification() || degree !=  dto.getDegree()) {
							
							if(degree !=  dto.getDegree()) {								
								if(iRow - degreeStartRow > 1) {							
									LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
								}	
								degreeStartRow =iRow;	
							}
							
							if(porgramSeq !=dto.getProgramSeq()){							
															
								if(iRow - classificationStartRow > 1) {							
									LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
								}	
								classificationStartRow = iRow;
								
								if(degree !=  dto.getDegree()) {								
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}	
								}
								degreeStartRow =iRow;
								
							} else {
								if(classification !=  dto.getClassification()) {							
									if(iRow - classificationStartRow > 1) {							
										LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
									}	
									classificationStartRow = iRow;
									
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}
									degreeStartRow =iRow;
								}
							}							
							
							if(porgramSeq !=dto.getProgramSeq()) {							
								if(iRow - programStartRow > 1) {							
									LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
								}
								programStartRow = iRow;
								dto.setNo(programNo);
								programNo++;
							}
						}						
						key = "";
						//programCode ="";
						porgramSeq = -1L;
						classification=-1;
						degree=-1;
					}					
					if(key == null || "".equals(key)) {
						//programStartRow = iRow;
						//classificationStartRow = iRow;
						//degreeStartRow =iRow;
						dto.setNo(programNo);
						//programNo++;
						porgramSeq = dto.getProgramSeq();
						//programCode = dto.getProgramCode();
						classification=dto.getClassification();
						degree=dto.getDegree();
						key = dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree();
					}					
					//key 생성 비교 Merge 되는 부분 비교 끝--------------------------------------------------------
					row = sheet.createRow((short) iRow);					
					iRow++;
					classification = dto.getClassification();
					setProgramReportAwardSummayView(workbook, sheet, row, dto, iRow, viewType);
				}
				//마지막 부분 merge 처리 시작----------------------------------------
				if(iRow - degreeStartRow > 1) {							
					LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
				}	
				if(iRow - classificationStartRow > 1) {							
					LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
				}	
				if(iRow - programStartRow > 1) {							
					LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
				}
				//마지막 부분 merge 처리 끝----------------------------------------

			}
			
			//cell merge
			ExcelStyle.setExcelMerge(sheet, mergeMapList);
			//final Integer[] receiptHiddenIndex = {SUMMARY_VIEW_REPORT_TYPE_NAME, SUMMARY_VIEW_BUDGET_NAME, SUMMARY_VIEW_AMOUNT, SUMMARY_VIEW_TOTAL_AMOUNT};
			
			//셀 숨김 처리
			//setHiddeColumns(sheet, viewType);
			/*
			sheet.setColumnHidden(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_BUDGET_NAME, true);
			sheet.setColumnHidden(SUMMARY_VIEW_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_TOTAL_AMOUNT, true);
			*/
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

	// 프로그램 총괄 관리 목록 프로그램, 장학금 여부별 summary excel export
	public ResponseEntity<?> downloadExcelMakingProgramAllSummaryViewList(HttpServletRequest request, List<ProgramAllSummaryViewDto> programAllSummaryViewDtoList,
			String filePath, String viewType) {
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
			
			
			//엑셀 셀 Merge를 위한 List HashMap 객체
			List<HashMap<String, Integer>> mergeMapList = new ArrayList<HashMap<String, Integer>>();
			HashMap<String, Integer> mergeHashMap = null;
			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());
				
			int iRow = 0;
			int programStartRow = 0;
			int classificationStartRow = 0;
			int degreeStartRow = 0;
			Long programNo =1L;
			//String programCode = "";
			Integer classification = -1;
			Integer degree = -1;
			Long porgramSeq = -1L;
			
			String key ="";
			if (programAllSummaryViewDtoList != null && programAllSummaryViewDtoList.size() > 0) {
				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderProgramAllSummayView( workbook, sheet, row, iRow, viewType );

				iRow++;		//1부터 시작
				ProgramAllSummaryViewDto dto = null;
				ProgramAllSummaryViewDto reportDto = null;
				programStartRow = iRow;
				classificationStartRow = iRow;
				degreeStartRow =iRow;
				for (int i = 0; i < programAllSummaryViewDtoList.size(); i++) {
					dto = programAllSummaryViewDtoList.get(i);
					//장학금도 표시함
					/*
					if("receipt".equals(viewType) && dto.getClassification() == 1 ){
						continue;
					}
					*/
					
					//key 생성 비교 Merge 되는 부분 비교 시작--------------------------------------------------------
					LOG.debug("programStartRow : " + programStartRow + ", classificationStartRow : " + classificationStartRow + ", degreeStartRow : " + degreeStartRow + ", iRow : " + iRow + ", key : " + key + ",  dto key :  " + dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree());
					if(key != null && !"".equals(key) && !key.equals(dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree())) {
						
						if(porgramSeq !=dto.getProgramSeq() || classification !=  dto.getClassification() || degree !=  dto.getDegree()) {
							
							if(degree !=  dto.getDegree()) {								
								if(iRow - degreeStartRow > 1) {							
									LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
								}	
								degreeStartRow =iRow;	
							}
							
							if(porgramSeq !=dto.getProgramSeq()){							
															
								if(iRow - classificationStartRow > 1) {							
									LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
								}	
								classificationStartRow = iRow;
								
								if(degree !=  dto.getDegree()) {								
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}	
								}
								degreeStartRow =iRow;
								
							} else {
								if(classification !=  dto.getClassification()) {							
									if(iRow - classificationStartRow > 1) {							
										LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
									}	
									classificationStartRow = iRow;
									
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}
									degreeStartRow =iRow;
								}
							}							
							
							if(porgramSeq !=dto.getProgramSeq()) {							
								if(iRow - programStartRow > 1) {							
									LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
								}
								programStartRow = iRow;
								dto.setNo(programNo);
								programNo++;
							}
						}						
						key = "";
						//programCode ="";
						porgramSeq = -1L;
						classification=-1;
						degree=-1;
					}					
					if(key == null || "".equals(key)) {
						//programStartRow = iRow;
						//classificationStartRow = iRow;
						//degreeStartRow =iRow;
						dto.setNo(programNo);
						//programNo++;
						porgramSeq = dto.getProgramSeq();
						//programCode = dto.getProgramCode();
						classification=dto.getClassification();
						degree=dto.getDegree();
						key = dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree();
					}					
					//key 생성 비교 Merge 되는 부분 비교 끝--------------------------------------------------------
					row = sheet.createRow((short) iRow);					
					iRow++;
					classification = dto.getClassification();
					setProgramAllSummayView(workbook, sheet, row, dto, iRow, viewType);
				}
				//마지막 부분 merge 처리 시작----------------------------------------
				if(iRow - degreeStartRow > 1) {							
					LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
				}	
				if(iRow - classificationStartRow > 1) {							
					LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
				}	
				if(iRow - programStartRow > 1) {							
					LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
				}
				//마지막 부분 merge 처리 끝----------------------------------------

			}
			
			//cell merge
			ExcelStyle.setExcelMerge(sheet, mergeMapList);
			//final Integer[] receiptHiddenIndex = {SUMMARY_VIEW_REPORT_TYPE_NAME, SUMMARY_VIEW_BUDGET_NAME, SUMMARY_VIEW_AMOUNT, SUMMARY_VIEW_TOTAL_AMOUNT};
			
			//셀 숨김 처리
			//setHiddeColumns(sheet, viewType);
			/*
			sheet.setColumnHidden(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_BUDGET_NAME, true);
			sheet.setColumnHidden(SUMMARY_VIEW_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_TOTAL_AMOUNT, true);
			*/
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


	// 프로그램 총괄 관리 목록 장학금 summary excel export
	public ResponseEntity<?> downloadExcelMakingProgramViewList(HttpServletRequest request, List<ProgramViewDto> programViewDtoList,
			String filePath, String viewType) {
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
			
			
			//엑셀 셀 Merge를 위한 List HashMap 객체
			List<HashMap<String, Integer>> mergeMapList = new ArrayList<HashMap<String, Integer>>();
			HashMap<String, Integer> mergeHashMap = null;
			// 페이지 number
			Footer footer = sheet.getFooter();
			footer.setRight("Page " + HeaderFooter.page() + " of " + HeaderFooter.numPages());
				
			int iRow = 0;
			int programStartRow = 0;
			int classificationStartRow = 0;
			int degreeStartRow = 0;
			Long programNo =1L;
			Long porgramSeq = -1L;
			//String programCode = "";
			Integer classification = -1;
			Integer degree = -1;
			String key ="";
			
			if (programViewDtoList != null && programViewDtoList.size() > 0) {
				// 시트 기본 스타일 적용
				// sheet = ExcelStyle.getSheetDefaultStyle(sheet);
				row = sheet.createRow((short) iRow);
				setExcelHeaderProgramView( workbook, sheet, row, iRow, viewType );

				iRow++;		//1부터 시작
				ProgramViewDto dto = null;
				ProgramViewDto reportDto = null;
				programStartRow = iRow;
				classificationStartRow = iRow;
				degreeStartRow =iRow;
				for (int i = 0; i < programViewDtoList.size(); i++) {
					dto = programViewDtoList.get(i);
					//장학금도 표시함
					/*
					if("receipt".equals(viewType) && dto.getClassification() == 1 ){
						continue;
					}
					*/
					
					LOG.debug("programStartRow : " + programStartRow + ", classificationStartRow : " + classificationStartRow + ", degreeStartRow : " + degreeStartRow + ", iRow : " + iRow + ", key : " + key + ",  dto key :  " + dto.getProgramSeq() + "_" + dto.getClassification() + "_" + dto.getDegree());
					
					//key 생성 비교 Merge 되는 부분 비교 시작--------------------------------------------------------
					if(key != null && !"".equals(key) && !key.equals(dto.getProgramCode() + "_" + dto.getClassification() + "_" + dto.getDegree())) {
						
						if(porgramSeq != dto.getProgramSeq() || classification !=  dto.getClassification() || degree !=  dto.getDegree()) {
							
							if(degree !=  dto.getDegree()) {								
								if(iRow - degreeStartRow > 1) {							
									LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
								}	
								degreeStartRow =iRow;	
							}
							
							if(porgramSeq != dto.getProgramSeq()){							

								if(iRow - classificationStartRow > 1) {							
									LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
								}	
								classificationStartRow = iRow;
																
								if(iRow - degreeStartRow > 1) {							
									LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
								}
								degreeStartRow =iRow;
								
							} else {
								if(classification !=  dto.getClassification()) {							
									if(iRow - classificationStartRow > 1) {							
										LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
									}	
									classificationStartRow = iRow;
									
									if(iRow - degreeStartRow > 1) {							
										LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
										setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
									}
									degreeStartRow =iRow;
								}
							}							
							
							if(porgramSeq != dto.getProgramSeq()) {							
								if(iRow - programStartRow > 1) {							
									LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
									setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
								}
								programStartRow = iRow;
								dto.setNo(programNo);
								programNo++;
							}
						}						
						key = "";
						//programCode ="";
						porgramSeq = -1L;
						classification=-1;
						degree=-1;
					}					
					if(key == null || "".equals(key)) {
						//programStartRow = iRow;
						//classificationStartRow = iRow;
						//degreeStartRow =iRow;
						dto.setNo(programNo);
						//programNo++;
						//programCode = dto.getProgramCode();
						porgramSeq = dto.getProgramSeq();
						classification=dto.getClassification();
						degree=dto.getDegree();
						key = dto.getProgramCode() + "_" + dto.getClassification() + "_" + dto.getDegree();
					}					
					//key 생성 비교 Merge 되는 부분 비교 끝--------------------------------------------------------

					
					row = sheet.createRow((short) iRow);					
					iRow++;
					classification = dto.getClassification();
					setProgramView(workbook, sheet, row, dto, iRow, viewType);
				}
				
				//마지막 부분 merge 처리 시작----------------------------------------
				if(iRow - degreeStartRow > 1) {							
					LOG.debug("MERGE --------------- degreeStartRow : " +degreeStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, DEGREE, degreeStartRow, iRow-1);
				}	
				if(iRow - classificationStartRow > 1) {							
					LOG.debug("MERGE --------------- classificationStartRow : " +classificationStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, CLASSIFICATION, classificationStartRow, iRow-1);
				}	
				if(iRow - programStartRow > 1) {							
					LOG.debug("MERGE --------------- programStartRow : " +programStartRow + ", iRow : " + iRow);
					setMergeMapList(mergeMapList, PROGRAM_CODE, programStartRow, iRow-1);
				}
				//마지막 부분 merge 처리 끝----------------------------------------
				
			}
			
			//cell merge
			ExcelStyle.setExcelMerge(sheet, mergeMapList);
			
			//셀 숨김 처리
			setHiddeColumns(sheet, viewType);
			/*
			sheet.setColumnHidden(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_BUDGET_NAME, true);
			sheet.setColumnHidden(SUMMARY_VIEW_AMOUNT, true);
			sheet.setColumnHidden(SUMMARY_VIEW_TOTAL_AMOUNT, true);
			*/
			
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

	
	public Resource download(FilePathProperties filePathProperties, Student student) throws IOException {
		try {
			Date date = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyy");
			String year = format.format(date);

			java.nio.file.Path fileSourceLocation = Paths.get(filePathProperties.getExcelDownload() + File.separator
					+ "excel" + File.separator + year + File.separator).toAbsolutePath().normalize();

			String fileName = student.getStudentNo() + "_" + student.getName() + ".xlsx";
			Path filePath = fileSourceLocation.resolve(fileName).normalize();
			Resource resource = new UrlResource(filePath.toUri());
			LOG.debug("filepathuri : " + filePath.toUri().toString() + ", fileName " + fileName);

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

	public static Object readValue(Cell cell) {

		Object object = null;
		try {
			object = new Object();
			switch (cell.getCellType()) {
			case NUMERIC:
				object = cell.getNumericCellValue();
				break;

			case STRING:
				object = cell.getStringCellValue();
				break;

			case BOOLEAN:
				object = cell.getBooleanCellValue();
				break;

			case BLANK:
				object = "";
				break;

			case FORMULA:
				cell.setCellType(CellType.NUMERIC);
				object = cell.getStringCellValue();
				break;

			default:
				object = "";
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return object;
	}

	// 학생 이수증 출력
	public String createCertificateDoc(FilePathProperties filePathProperties, ProgramApplyDto studentInProgram) {

		Student student = studentInProgram.getStudent();
		Program program = studentInProgram.getProgram();
		Department department = studentInProgram.getDepartment();
		Annual annual = program.getAnnual();

		Date startDate = program.getRecruitStartDate();
		Date endDate = program.getRecruitEndDate();
		LOG.info("startDate: " + startDate);
		LOG.info("endDate: " + endDate);

		Date date = new Date();
		SimpleDateFormat format1 = new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat format4 = new SimpleDateFormat("yyyy-MM-dd");
		String year = format1.format(date).substring(0, 4);
		String paths = "";

		String version = "xlsx";
		try {

			String studentNo = "";
			// Workbook 취득.

			Workbook workbook = getWorkbook(filePathProperties.getForms() + "/" + CERTIFICATE_FILE, version);
			CellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
			cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

			// Workbook안에 시트 취득
			Sheet sheet = workbook.getSheetAt(0);
			// Sheet에서 셀 취득 후 데이터 설정

			// 고정부분 시작

//            if(nonNull(program.getScheduleStartDate())){
			if (nonNull(program.getAnnual().getStartDate())) {
//                getCell(sheet,5,3).setCellValue(program.getScheduleStartDate().toString().substring(0,4));//년도
				getCell(sheet, 5, 3).setCellValue(program.getAnnual().getStartDate().toString().substring(0, 4));
			}
			;

			if (nonNull(student.getName())) {
				getCell(sheet, 9, 4).setCellValue(student.getName()); // 성명
			}

//            if(nonNull(student.getMajor()) && nonNull(student.getMajor().getDepartment()) && nonNull(student.getMajor().getDepartment().getUniversity())){
			if (nonNull(department.getUniversity()) && nonNull(department.getUniversity().getName())
					&& nonNull(department.getName())) {

//                getCell(sheet, 11, 4).setCellValue(student.getMajor().getDepartment().getUniversity().getName()+" "+student.getMajor().getDepartment().getName());//소속
				getCell(sheet, 11, 4).setCellValue(department.getUniversity().getName() + " " + department.getName());
			}

			// 학번
			getCell(sheet, 13, 4).setCellValue(student.getStudentNo());

			if (nonNull(program.getName())) {
				getCell(sheet, 15, 4).setCellValue(program.getName());
			}
			if (nonNull(program.getScheduleStartDate())) {
				getCell(sheet, 17, 4).setCellValue(program.getScheduleStartDate());
			}
			if (nonNull(program.getScheduleEndDate())) {
				getCell(sheet, 17, 9).setCellValue(program.getScheduleEndDate());
			}

			if (nonNull(studentInProgram.getCompletionDate())) {
				getCell(sheet, 23, 10).setCellValue(studentInProgram.getCompletionDate().toString().substring(0, 4));
			}

			if (nonNull(student.getCourse().getName()) && nonNull(program.getName())) {
				getCell(sheet, 25, 1)
						.setCellValue(student.getCourse().getName() + "트랙" + " " + program.getName() + "프로그램 을");
			}

			if (nonNull(studentInProgram.getCompletionDate())) {
				getCell(sheet, 30, 5).setCellValue(studentInProgram.getCompletionDate().toString().substring(0, 4));
				getCell(sheet, 30, 9).setCellValue(studentInProgram.getCompletionDate().toString().substring(5, 7));
				getCell(sheet, 30, 12).setCellValue(studentInProgram.getCompletionDate().toString().substring(8, 10));
			}

			// 파일 경로 설정
			String path = filePathProperties.getExcelDownload() + "/excel/" + year + "/";

			File f = new File(path);

			if (!f.exists()) {
				f.mkdirs();
			}

			paths = path + student.getStudentNo() + "_" + student.getName() + "." + version;
			writeExcel(workbook, paths);

			workbook.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return paths;
	}

	//헤더 처리
	public void setExcelHeaderStaffContactDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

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
		cell.setCellValue("구분");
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
		cell.setCellValue("학부/학과");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("부서");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("직위");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("이름");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("전화번호");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("모바일");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 10;
		cell = row.createCell(j);
		cell.setCellValue("이메일");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 11;
		cell = row.createCell(j);
		cell.setCellValue("비고");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		// 타이틀 생성 End--------------------------------------

	}
	
	//개별 데이터 처리(gub: 0)
	public void setExcelBodyStaffContactDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, StaffContactDto dto,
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
		
		// 구분
		j = 1;
		cell = row.createCell(j);
		if (dto.getAffiliationName() != null) {
			cell.setCellValue(dto.getAffiliationName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 대학교
		j = 2;
		cell = row.createCell(j);
		if (dto.getUniversity() != null
				&& dto.getUniversity().getName() != null) {
			cell.setCellValue(dto.getUniversity().getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//트랙
		j = 3;
		cell = row.createCell(j);
		if (dto.getDepartment() != null
				&& dto.getDepartment().getCourse() != null
				&& dto.getDepartment().getCourse().getName() != null) {
			cell.setCellValue(dto.getDepartment().getCourse().getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 학부/학과
		j = 4;
		cell = row.createCell(j);
		if (dto.getDepartment() != null) {
			cell.setCellValue(dto.getDepartment().getName());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 부서
		j = 5;
		cell = row.createCell(j);
		if (dto.getDepartmentName() != null) {
			cell.setCellValue(dto.getDepartmentName());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 직위
		j = 6;
		cell = row.createCell(j);
		if (dto.getJobTitleName() != null) {
			cell.setCellValue(dto.getJobTitleName());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 이름
		j = 7;
		cell = row.createCell(j);
		if (dto.getName() != null) {
			cell.setCellValue(dto.getName());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 전화번호
		j = 8;
		cell = row.createCell(j);
		if (dto.getPhone() != null) {
			cell.setCellValue(dto.getPhone());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 모바일
		j = 9;
		cell = row.createCell(j);
		if (dto.getMobile() != null) {
			cell.setCellValue(dto.getMobile());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 이메일
		j = 10;
		cell = row.createCell(j);
		if (dto.getEmail() != null) {
			cell.setCellValue(dto.getEmail());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 비고
		j = 11;
		cell = row.createCell(j);
		if (dto.getNote() != null) {
			cell.setCellValue(dto.getNote());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
	}
	
	// 프로그램 총괄 관리 목록 장학금 summary - 헤더 처리
	public void setExcelHeaderProgramAwardSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow, String viewType) {


		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);


		// 엑셀의 셀
		XSSFCell cell = null;
		
		// 타이틀 생성 Start--------------------------------------		
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue("구분");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_NO);
		cell.setCellValue("No");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue("프로그램분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue("호");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue("단위사업");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue("분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue("일시");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue("유형");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue("신청학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
				
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		cell.setCellValue("신청예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		cell.setCellValue("상태");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue("내용");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue("참여학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		int increase=0;		//보기설정  : 접수순에 따른 예산 관련 항목 삭제 처리를 위해 사용하는 변수 
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;		//예산비목, 금액 2개 제거
		}

		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);
		cell.setCellValue("사용예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue("협력기간/산업체");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue("기관역할");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue("프로그램 결과 및 요약");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue("만족도");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue("활동수기");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue("자료");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){			
			
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue("예산비목");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue("금액");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			
		}		
		// 타이틀 생성 End--------------------------------------

	}

	// 프로그램 총괄 관리 목록 장학금 summary - 개별 데이터 처리
	public void setProgramAwardSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, ProgramAwardSummaryViewDto dto,
			Integer iRow, String viewType) {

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
		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 구분
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue(dto.getGubName() != null ? dto.getGubName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// No
		cell = row.createCell(SUMMARY_VIEW_NO);
		//cell.setCellValue(iRow-1);	//타이틀이 포함됨
		//cell.setCellValue(dto.getProgramSeq() != null ? dto.getProgramSeq() : 0);
		cell.setCellValue(dto.getNo() != null ? dto.getNo() : 0);
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 연차
		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue(dto.getAnnualName() != null ? dto.getAnnualName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 대학교 코드
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue(dto.getUniversityCode() != null ? dto.getUniversityCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 트랙 코드
		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue(dto.getCourseCode() != null ? dto.getCourseCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 분류
		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue(dto.getProgramTopBottomId() != null ? dto.getProgramTopBottomId() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);


		// 호(접수 일자  + Seq)
		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue(dto.getReceiptDateSeqString() != null ? dto.getReceiptDateSeqString() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 단위사업
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue(dto.getBusinessProgramName() != null ? dto.getBusinessProgramName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 분류
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue(dto.getProgramClassificationName() != null ? dto.getProgramClassificationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 일시
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue(dto.getPeriod() != null ? dto.getPeriod() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 유형(프로그램 이름(하))
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue(dto.getProgramBottomName() != null ? dto.getProgramBottomName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 비목
		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue(dto.getProgramBudgetName() != null ? dto.getProgramBudgetName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 코드
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue(dto.getProgramCode() != null ? dto.getProgramCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 프로그램 명
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue(dto.getName() != null ? dto.getName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 신청학생(정원)
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue(dto.getMemberCount() != null ? dto.getMemberCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);	
		
		// 신청예산
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		
		// 상태
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyStatusName() != null ? dto.getAwardApplyStatusName() : "");
		} else {			
			cell.setCellValue(dto.getProgramStatusName() != null ? dto.getProgramStatusName() : "");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 내용
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue(dto.getReportTypeName() != null ? dto.getReportTypeName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 참여 학생
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue(dto.getTotalCount() != null ? dto.getTotalCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		int increase=0;
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;
		}
		
		// 사용예산
		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getReportTotalAmount() != null ? dto.getReportTotalAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getTotalAmount() != null ? dto.getTotalAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		// 협력기관/산업체
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue(dto.getRelationName() != null ? dto.getRelationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 기관역할
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue(dto.getCooperationName() != null ? dto.getCooperationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 결과 및 요약
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue(dto.getProgramContent() != null ? dto.getProgramContent() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);		
		
		// 만족도
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue(dto.getSatisfactionCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		// 학생수기
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue(dto.getProgramReviewCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
	
		// 자료
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue(dto.getData() != null ? dto.getData() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
							
		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){	
			
			// 예산 비목
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue(dto.getBudgetName() != null ? dto.getBudgetName() : "");
			cell.setCellStyle(bodyStyleStringCenterMiddle);
			
			// 금액
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue(dto.getAmount() != null ? dto.getAmount() : 0);
			cell.setCellStyle(bodyStyleCurrencyRightMiddle);
			
		}
	}

	// 프로그램 총괄 관리 목록 보고서 summary,  장학금 summary - 헤더 처리
	public void setExcelHeaderProgramReportAwardSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow, String viewType) {


		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);


		// 엑셀의 셀
		XSSFCell cell = null;
		
		// 타이틀 생성 Start--------------------------------------		
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue("구분");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_NO);
		cell.setCellValue("No");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue("프로그램분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue("호");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue("단위사업");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue("분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue("일시");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue("유형");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue("신청학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
				
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		cell.setCellValue("신청예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		cell.setCellValue("상태");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue("내용");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue("참여학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		int increase=0;		//보기설정  : 접수순에 따른 예산 관련 항목 삭제 처리를 위해 사용하는 변수 
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;		//예산비목, 금액 2개 제거
		}

		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);
		cell.setCellValue("사용예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue("협력기간/산업체");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue("기관역할");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue("프로그램 결과 및 요약");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue("만족도");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue("활동수기");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue("자료");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){			
			
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue("예산비목");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue("금액");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			
		}		
		// 타이틀 생성 End--------------------------------------

	}

	// 프로그램 총괄 관리 목록 보고서 summary, 장학금 summary - 개별 데이터 처리
	public void setProgramReportAwardSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, ProgramReportAwardSummaryViewDto dto,
			Integer iRow, String viewType) {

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
		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 구분
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue(dto.getGubName() != null ? dto.getGubName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// No
		cell = row.createCell(SUMMARY_VIEW_NO);
		//cell.setCellValue(iRow-1);	//타이틀이 포함됨
		//cell.setCellValue(dto.getProgramSeq() != null ? dto.getProgramSeq() : 0);
		cell.setCellValue(dto.getNo() != null ? dto.getNo() : 0);
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 연차
		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue(dto.getAnnualName() != null ? dto.getAnnualName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 대학교 코드
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue(dto.getUniversityCode() != null ? dto.getUniversityCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 트랙 코드
		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue(dto.getCourseCode() != null ? dto.getCourseCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 분류
		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue(dto.getProgramTopBottomId() != null ? dto.getProgramTopBottomId() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);


		// 호(접수 일자  + Seq)
		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue(dto.getReceiptDateSeqString() != null ? dto.getReceiptDateSeqString() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 단위사업
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue(dto.getBusinessProgramName() != null ? dto.getBusinessProgramName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 분류
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue(dto.getProgramClassificationName() != null ? dto.getProgramClassificationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 일시
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue(dto.getPeriod() != null ? dto.getPeriod() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 유형(프로그램 이름(하))
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue(dto.getProgramBottomName() != null ? dto.getProgramBottomName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 비목
		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue(dto.getProgramBudgetName() != null ? dto.getProgramBudgetName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 코드
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue(dto.getProgramCode() != null ? dto.getProgramCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 프로그램 명
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue(dto.getName() != null ? dto.getName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 신청학생(정원)
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue(dto.getMemberCount() != null ? dto.getMemberCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);	
		
		// 신청예산
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		
		// 상태
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyStatusName() != null ? dto.getAwardApplyStatusName() : "");
		} else {			
			cell.setCellValue(dto.getProgramStatusName() != null ? dto.getProgramStatusName() : "");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 내용
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue(dto.getReportTypeName() != null ? dto.getReportTypeName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 참여 학생
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue(dto.getTotalCount() != null ? dto.getTotalCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		int increase=0;
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;
		}
		
		// 사용예산
		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);		
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getReportTotalAmount() != null ? dto.getReportTotalAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getTotalAmount() != null ? dto.getTotalAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		// 협력기관/산업체
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue(dto.getRelationName() != null ? dto.getRelationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 기관역할
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue(dto.getCooperationName() != null ? dto.getCooperationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 결과 및 요약
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue(dto.getProgramContent() != null ? dto.getProgramContent() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);		
		
		// 만족도
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue(dto.getSatisfactionCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		// 학생수기
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue(dto.getProgramReviewCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
	
		// 자료
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue(dto.getData() != null ? dto.getData() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
							
		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){	
			
			// 예산 비목
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue(dto.getBudgetName() != null ? dto.getBudgetName() : "");
			cell.setCellStyle(bodyStyleStringCenterMiddle);
			
			// 금액
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue(dto.getAmount() != null ? dto.getAmount() : 0);
			cell.setCellStyle(bodyStyleCurrencyRightMiddle);
			
		}
	}
	
	// 프로그램 총괄 관리 프로그램, 장학금여부별 summary - 헤더 처리
	public void setExcelHeaderProgramAllSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow, String viewType) {


		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);


		// 엑셀의 셀
		XSSFCell cell = null;
		
		// 타이틀 생성 Start--------------------------------------		
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue("구분");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_NO);
		cell.setCellValue("No");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue("프로그램분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue("호");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue("단위사업");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue("분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue("일시");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue("유형");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue("신청학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
				
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		cell.setCellValue("신청예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		cell.setCellValue("상태");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue("내용");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue("참여학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		int increase=0;		//보기설정  : 접수순에 따른 예산 관련 항목 삭제 처리를 위해 사용하는 변수 
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;		//예산비목, 금액 2개 제거
		}

		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);
		cell.setCellValue("사용예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue("협력기간/산업체");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue("기관역할");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue("프로그램 결과 및 요약");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue("만족도");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue("활동수기");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue("자료");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){			
			
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue("예산비목");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue("금액");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			
		}		
		// 타이틀 생성 End--------------------------------------

	}

	// 프로그램 총괄 관리 프로그램, 장학금여부별 summary - 개별 데이터 처리
	public void setProgramAllSummayView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, ProgramAllSummaryViewDto dto,
			Integer iRow, String viewType) {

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
		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 구분
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue(dto.getGubName() != null ? dto.getGubName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// No
		cell = row.createCell(SUMMARY_VIEW_NO);
		//cell.setCellValue(iRow-1);	//타이틀이 포함됨
		//cell.setCellValue(dto.getProgramSeq() != null ? dto.getProgramSeq() : 0);
		cell.setCellValue(dto.getNo() != null ? dto.getNo() : 0);
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 연차
		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue(dto.getAnnualName() != null ? dto.getAnnualName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 대학교 코드
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue(dto.getUniversityCode() != null ? dto.getUniversityCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 트랙 코드
		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue(dto.getCourseCode() != null ? dto.getCourseCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 분류
		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue(dto.getProgramTopBottomId() != null ? dto.getProgramTopBottomId() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);


		// 호(접수 일자  + Seq)
		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue(dto.getReceiptDateSeqString() != null ? dto.getReceiptDateSeqString() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 단위사업
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue(dto.getBusinessProgramName() != null ? dto.getBusinessProgramName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 분류
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue(dto.getProgramClassificationName() != null ? dto.getProgramClassificationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 일시
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue(dto.getPeriod() != null ? dto.getPeriod() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 유형(프로그램 이름(하))
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue(dto.getProgramBottomName() != null ? dto.getProgramBottomName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 비목
		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue(dto.getProgramBudgetName() != null ? dto.getProgramBudgetName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 코드
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue(dto.getProgramCode() != null ? dto.getProgramCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 프로그램 명
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue(dto.getName() != null ? dto.getName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 신청학생(정원)
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue(dto.getMemberCount() != null ? dto.getMemberCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);	
		
		// 신청예산
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		
		// 상태
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyStatusName() != null ? dto.getAwardApplyStatusName() : "");
		} else {			
			cell.setCellValue(dto.getProgramStatusName() != null ? dto.getProgramStatusName() : "");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 내용
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue(dto.getReportTypeName() != null ? dto.getReportTypeName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 참여 학생
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue(dto.getTotalCount() != null ? dto.getTotalCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		int increase=0;
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;
		}
		
		// 사용예산
		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);	
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getReportTotalAmount() != null ? dto.getReportTotalAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getTotalAmount() != null ? dto.getTotalAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		// 협력기관/산업체
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue(dto.getRelationName() != null ? dto.getRelationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 기관역할
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue(dto.getCooperationName() != null ? dto.getCooperationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 결과 및 요약
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue(dto.getProgramContent() != null ? dto.getProgramContent() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);		
		
		// 만족도
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue(dto.getSatisfactionCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		// 학생수기
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue(dto.getProgramReviewCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
	
		// 자료
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue(dto.getData() != null ? dto.getData() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
							
		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){	
			
			// 예산 비목
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue(dto.getBudgetName() != null ? dto.getBudgetName() : "");
			cell.setCellStyle(bodyStyleStringCenterMiddle);
			
			// 금액
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue(dto.getAmount() != null ? dto.getAmount() : 0);
			cell.setCellStyle(bodyStyleCurrencyRightMiddle);
			
		}
	}
		
	// 프로그램 총괄 관리 목록 장학금 summary - 헤더 처리
	public void setExcelHeaderProgramView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow, String viewType) {

		CellStyle headerStyleStringCenterMiddle = ExcelStyle.getHeaderStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.ALIGN_CENTER, ExcelStyle.VALIGN_MIDDLE);

		// 엑셀의 셀
		XSSFCell cell = null;
		
		// 타이틀 생성 Start--------------------------------------		
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue("구분");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_NO);
		cell.setCellValue("No");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue("연차");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue("프로그램분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue("호");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue("단위사업");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue("분류");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue("일시");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue("유형");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue("프로그램비목");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue("프로그램코드");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue("프로그램명");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue("신청학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
				
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		cell.setCellValue("신청예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		cell.setCellValue("상태");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue("내용");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue("참여학생");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		int increase=0;		//보기설정  : 접수순에 따른 예산 관련 항목 삭제 처리를 위해 사용하는 변수 
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;		//예산비목, 금액 2개 제거
		}

		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);
		cell.setCellValue("사용예산");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue("협력기간/산업체");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue("기관역할");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue("프로그램 결과 및 요약");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue("만족도");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue("활동수기");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue("자료");
		cell.setCellStyle(headerStyleStringCenterMiddle);

		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){			
			
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue("예산비목");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue("금액");
			cell.setCellStyle(headerStyleStringCenterMiddle);
			
			
		}		
		// 타이틀 생성 End--------------------------------------

	}

	// 프로그램 총괄 관리 목록 장학금 summary - 개별 데이터 처리
	public void setProgramView(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, ProgramViewDto dto,
			Integer iRow, String viewType) {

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
		CellStyle bodyStylePointRightMiddle = ExcelStyle.getBodyStyle(workbook, ExcelStyle.DEFAULT,
				ExcelStyle.DATA_TYPE_POINT_1, ExcelStyle.ALIGN_RIGHT, ExcelStyle.VALIGN_MIDDLE);

		// 구분
		cell = row.createCell(SUMMARY_VIEW_GUB);
		cell.setCellValue(dto.getGubName() != null ? dto.getGubName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// No
		cell = row.createCell(SUMMARY_VIEW_NO);
		//cell.setCellValue(iRow-1);	//타이틀이 포함됨
		//cell.setCellValue(dto.getProgramSeq() != null ? dto.getProgramSeq() : 0);
		cell.setCellValue(dto.getNo() != null ? dto.getNo() : 0);
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 연차
		cell = row.createCell(SUMMARY_VIEW_ANNUAL);
		cell.setCellValue(dto.getAnnualName() != null ? dto.getAnnualName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 대학교 코드
		cell = row.createCell(SUMMARY_VIEW_UNIVERSITY);
		cell.setCellValue(dto.getUniversityCode() != null ? dto.getUniversityCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 트랙 코드
		cell = row.createCell(SUMMARY_VIEW_COURSE);
		cell.setCellValue(dto.getCourseCode() != null ? dto.getCourseCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);

		// 프로그램 분류
		cell = row.createCell(SUMMARY_VIEW_TOP_AND_BOTTOM);
		cell.setCellValue(dto.getProgramTopBottomId() != null ? dto.getProgramTopBottomId() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);


		// 호(접수 일자  + Seq)
		cell = row.createCell(SUMMARY_VIEW_RECEIPT_DATE_SEQ);
		cell.setCellValue(dto.getReceiptDateSeqString() != null ? dto.getReceiptDateSeqString() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 단위사업
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUSINESS_NAME);
		cell.setCellValue(dto.getBusinessProgramName() != null ? dto.getBusinessProgramName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 분류
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CLASSIFICATION);
		cell.setCellValue(dto.getProgramClassificationName() != null ? dto.getProgramClassificationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 일시
		cell = row.createCell(SUMMARY_VIEW_PERIOD);
		cell.setCellValue(dto.getPeriod() != null ? dto.getPeriod() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 유형(프로그램 이름(하))
		cell = row.createCell(SUMMARY_VIEW_BOTTOM);
		cell.setCellValue(dto.getProgramBottomName() != null ? dto.getProgramBottomName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 비목
		cell = row.createCell(SUMMARY_VIEW_RPOGRAM_BUDGET_NAME);
		cell.setCellValue(dto.getProgramBudgetName() != null ? dto.getProgramBudgetName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 코드
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CODE);
		cell.setCellValue(dto.getProgramCode() != null ? dto.getProgramCode() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 프로그램 명
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_NAME);
		cell.setCellValue(dto.getName() != null ? dto.getName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 신청학생(정원)
		cell = row.createCell(SUMMARY_VIEW_MEMBER_COUNT);
		cell.setCellValue(dto.getMemberCount() != null ? dto.getMemberCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);	
		
		// 신청예산
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_BUDGET_AMOUNT);
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getProgramBudgetAmount() != null ? dto.getProgramBudgetAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		
		// 상태
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_STATUS_NAME);
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyStatusName() != null ? dto.getAwardApplyStatusName() : "");
		} else {			
			cell.setCellValue(dto.getProgramStatusName() != null ? dto.getProgramStatusName() : "");
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 내용
		cell = row.createCell(SUMMARY_VIEW_REPORT_TYPE_NAME);
		cell.setCellValue(dto.getReportTypeName() != null ? dto.getReportTypeName() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 참여 학생
		cell = row.createCell(SUMMARY_VIEW_TOTAL_COUNT);
		cell.setCellValue(dto.getTotalCount() != null ? dto.getTotalCount() : 0);
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		int increase=0;
		if("receipt".equals(viewType) || "program".equals(viewType)) {
			increase=-2;
		}
		
		// 사용예산
		cell = row.createCell(SUMMARY_VIEW_TOTAL_AMOUNT+increase);		
		/*
		if(dto.getClassification() == 1) {	//장학금인경우		
			cell.setCellValue(dto.getAwardApplyTotalAmount() != null ? dto.getAwardApplyTotalAmount() : 0);
		} else {			
			cell.setCellValue(dto.getReportTotalAmount() != null ? dto.getReportTotalAmount() : 0);
		}
		*/
		cell.setCellValue(dto.getTotalAmount() != null ? dto.getTotalAmount() : 0);
		cell.setCellStyle(bodyStyleCurrencyRightMiddle);
		
		// 협력기관/산업체
		cell = row.createCell(SUMMARY_VIEW_RELATION_NAME+increase);
		cell.setCellValue(dto.getRelationName() != null ? dto.getRelationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 기관역할
		cell = row.createCell(SUMMARY_VIEW_COOPERATION_NAME+increase);
		cell.setCellValue(dto.getCooperationName() != null ? dto.getCooperationName() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 프로그램 결과 및 요약
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_CONTENT+increase);
		cell.setCellValue(dto.getProgramContent() != null ? dto.getProgramContent() : "");
		cell.setCellStyle(bodyStyleStringLeftMiddle);		
		
		// 만족도
		cell = row.createCell(SUMMARY_VIEW_STATISFACTION_COUNT+increase);
		cell.setCellValue(dto.getSatisfactionCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
		
		// 학생수기
		cell = row.createCell(SUMMARY_VIEW_PROGRAM_REVIEW_COUNT+increase);
		cell.setCellValue(dto.getProgramReviewCount());
		cell.setCellStyle(bodyStyleLongCenterMiddle);		
	
		// 자료
		cell = row.createCell(SUMMARY_VIEW_DATA+increase);
		cell.setCellValue(dto.getData() != null ? dto.getData() : "");
		cell.setCellStyle(bodyStyleStringCenterMiddle);
							
		//접수, 프로그램 순이 아닌경우만 항목 표시
		if(!"receipt".equals(viewType) && !"program".equals(viewType)){	
			
			// 예산 비목
			cell = row.createCell(SUMMARY_VIEW_BUDGET_NAME);
			cell.setCellValue(dto.getBudgetName() != null ? dto.getBudgetName() : "");
			cell.setCellStyle(bodyStyleStringCenterMiddle);
			
			// 금액
			cell = row.createCell(SUMMARY_VIEW_AMOUNT);
			cell.setCellValue(dto.getAmount() != null ? dto.getAmount() : 0);
			cell.setCellStyle(bodyStyleCurrencyRightMiddle);
			
		}
	}

	//Merge 할 항목 List 에 추가 후 반환
	public List<HashMap<String, Integer>> setMergeMapList(List<HashMap<String, Integer>> mergeMapList, Integer gub, Integer startRow, Integer endRow ) {
		//List<HashMap<String, Integer>> mergeMapList = new ArrayList<HashMap<String, Integer>>();
		HashMap<String, Integer> mergeHashMap = null;		
		
		switch (gub) {
		case PROGRAM_CODE:
			for (int i = 0; i < programIndex.length; i++) {			
				mergeHashMap = new HashMap<String, Integer>();
				mergeHashMap.put("sr", startRow);
				mergeHashMap.put("er", endRow);
				mergeHashMap.put("sc", programIndex[i]);
				mergeHashMap.put("ec", programIndex[i]);				
				mergeMapList.add(mergeHashMap);
			}
			break;

		case CLASSIFICATION:
			for (int i = 0; i < classificationIndex.length; i++) {			
				mergeHashMap = new HashMap<String, Integer>();
				mergeHashMap.put("sr", startRow);
				mergeHashMap.put("er", endRow);
				mergeHashMap.put("sc", classificationIndex[i]);
				mergeHashMap.put("ec", classificationIndex[i]);
				mergeMapList.add(mergeHashMap);
			}
			break;
			
		case DEGREE:
			for (int i = 0; i < degreeIndex.length; i++) {			
				mergeHashMap = new HashMap<String, Integer>();
				mergeHashMap.put("sr", startRow);
				mergeHashMap.put("er", endRow);
				mergeHashMap.put("sc", degreeIndex[i]);
				mergeHashMap.put("ec", degreeIndex[i]);
				mergeMapList.add(mergeHashMap);
			}
			break;
			

			
		default:
			break;
		}
		
		return mergeMapList;		
	}
	
	//셀 숨김 처리
	public void setHiddeColumns(XSSFSheet sheet, String viewType) {
		if("receipt".equals(viewType)){
			for (int i = 0; i < receiptHiddenIndex.length; i++) {
				sheet.setColumnHidden(receiptHiddenIndex[i], true);
			}
		}
	}
}
