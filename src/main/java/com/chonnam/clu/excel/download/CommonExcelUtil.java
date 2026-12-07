package com.chonnam.clu.excel.download;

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

public class CommonExcelUtil {

	private final Logger LOG = LogManager.getLogger(CommonExcelUtil.class);
	
	public ResponseEntity<Resource> getResourceResponseEntity(HttpServletRequest request, String filePath) {
		String path = "";
		String fileName = "";
		Resource resource = FileUtils.loadFileasResource(filePath);
		File file = new File(filePath);
		path = file.getParentFile().toString();
		fileName = file.getName();
		String mimeType = URLConnection.guessContentTypeFromName(file.getName());
		if (mimeType == null) {
			mimeType = "application/octet-stream";
		}

		HttpHeaders headers = new HttpHeaders();
		// 파일 인코딩
		String browser = request.getHeader("User-Agent");
		fileName = FileUtils.fileEncodingByrowser(fileName, browser);

		// headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" +
		// URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"");
		headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\";");
		headers.setCacheControl("no-cache");
		headers.setContentType(MediaType.parseMediaType(mimeType));
		return new ResponseEntity<>(resource, headers, HttpStatus.OK);
	}
	
	public String getNullToString(Long l) {
		return l == null ? "" : "" + l;
	}

	public String getNullToString(Integer i) {
		return i == null ? "" : "" + i;
	}
}
