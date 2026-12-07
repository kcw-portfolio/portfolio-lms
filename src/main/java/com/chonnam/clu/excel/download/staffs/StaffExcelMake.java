package com.chonnam.clu.excel.download.staffs;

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
import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.dto.StaffDto;

/*
 * 사용안함
 */
public class StaffExcelMake {

	private final Logger LOG = LogManager.getLogger(StaffExcelMake.class);

	// 연락처 목록 목록 excel export-연락망 조회 목록 항목 및 순서 동일하게 유지
	public ResponseEntity<?> downloadExcelMakingStaffList(HttpServletRequest request,
			List<StaffDto> staffDtoList, String filePath) {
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
			if (staffDtoList != null && staffDtoList.size() > 0) {
				int iRow = 0;
				row = sheet.createRow((short) iRow);
				// 타이틀 생성 Start--------------------------------------
				setExcelHeaderStaffDefault(workbook, sheet, row, iRow);
				// 타이틀 생성 End--------------------------------------
				iRow++;
				// for(Map<String,Object>mapobject : list){
				for (int i = 0; i < staffDtoList.size(); i++) {
					// 시트에 하나의 행을 생성한다(i 값이 0이면 첫번째 줄에 해당)
					row = sheet.createRow((short) iRow);
					iRow++;
					setExcelBodyStaffDefault(workbook, sheet, row, staffDtoList.get(i), iRow);					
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
	public void setExcelHeaderStaffDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, Integer iRow) {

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
		cell.setCellValue("아이디");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 2;
		cell = row.createCell(j);
		cell.setCellValue("이름");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 3;
		cell = row.createCell(j);
		cell.setCellValue("연락처");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 4;
		cell = row.createCell(j);
		cell.setCellValue("이메일");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 5;
		cell = row.createCell(j);
		cell.setCellValue("대학교");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 6;
		cell = row.createCell(j);
		cell.setCellValue("학과(학부)");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 7;
		cell = row.createCell(j);
		cell.setCellValue("트랙");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 8;
		cell = row.createCell(j);
		cell.setCellValue("직위");
		cell.setCellStyle(headerStyleStringCenterMiddle);
		j = 9;
		cell = row.createCell(j);
		cell.setCellValue("권한등급");
		cell.setCellStyle(headerStyleStringCenterMiddle);		
		// 타이틀 생성 End--------------------------------------

	}
		
	//개별 데이터 처리
	public void setExcelBodyStaffDefault(XSSFWorkbook workbook, XSSFSheet sheet, XSSFRow row, StaffDto dto,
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
		
		// 아이디
		j = 1;
		cell = row.createCell(j);
		if (dto.getId() != null) {
			cell.setCellValue(dto.getId());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 이름
		j = 2;
		cell = row.createCell(j);
		if (dto.getName() != null) {
			cell.setCellValue(dto.getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		//연락처
		j = 3;
		cell = row.createCell(j);
		if (dto.getPhone() != null) {
			cell.setCellValue(dto.getPhone());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 이메일
		j = 4;
		cell = row.createCell(j);
		if (dto.getEmail() != null) {
			cell.setCellValue(dto.getEmail());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 대학교
		j = 5;
		cell = row.createCell(j);
		if (dto.getUniversity() != null && dto.getUniversity().getName() != null) {
			cell.setCellValue( dto.getUniversity().getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 학과(학부)
		j = 6;
		cell = row.createCell(j);
		if (dto.getDepartment() != null && dto.getDepartment().getName() != null) {
			cell.setCellValue(dto.getDepartment().getName());
		}
		cell.setCellStyle(bodyStyleStringLeftMiddle);
		
		// 트랙
		j = 7;
		cell = row.createCell(j);
		if (dto.getCourse() != null && dto.getCourse().getName() != null) {
			cell.setCellValue(dto.getCourse().getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 직위
		j = 8;
		cell = row.createCell(j);
		if (dto.getPositionName() != null) {
			cell.setCellValue(dto.getPositionName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);
		
		// 권한등급
		j = 9;
		cell = row.createCell(j);
		if (dto.getLevel() != null && dto.getLevel().getName() != null) {
			cell.setCellValue(dto.getLevel().getName());
		}
		cell.setCellStyle(bodyStyleStringCenterMiddle);	
	}
}
