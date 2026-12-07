package com.chonnam.clu.program.controllers;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.download.CommonExcelUtil;
import com.chonnam.clu.excel.inf.Writer;
import com.chonnam.clu.excel.utils.ExcelHeader;
import com.chonnam.clu.excel.utils.ExcelPath;
import com.chonnam.clu.excel.utils.StreamingWriter;
import com.chonnam.clu.file.utils.FileSaver;
import com.chonnam.clu.program.dto.ProgramReportView;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.services.ProgressReportService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Produces;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/programs/reports/progressreports")
public class ProgressReportController {

	/* 중간보고서 */
	@Autowired
	private ProgressReportService progressReportService;

	@Autowired
	private FilePathProperties propFilePath;

	private Logger LOG = LogManager.getLogger(ProgressReportController.class);

	final String REPORT_LIST_FILE = "프로그램 보고서 목록";

//	@RequestMapping(method = RequestMethod.GET)
//	@ResponseStatus(value = HttpStatus.OK)
//	@GetMapping("/types/old")
//	public Map<String, Object> findAllBefore(@RequestParam Map<String, String> params, Pageable pageable) {
//		Integer pageNum;
//		pageNum = pageable.getPageNumber();
//
//		if (pageNum > 0)
//			pageNum--;
//		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
//
//		ReportType type = ProgramReport.progressReportTypeInstance();
//		Specification<ProgramReport> programReportSpecification = CommonSpec.getReportSpecification(params, type);
//
//		return progressReportService.findAllBefore(programReportSpecification, pageable);
//
//	}
	
	//프로그램 중간 보고서 목록 조회
 	@GetMapping()
 	public <T> ResponseEntity<?> findAll(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
 		SearchParam searchParam = null;
 		SearchParameterSet searchParameterSet = new SearchParameterSet();
 		T t = null;
 		try {

 			searchParam = searchParameterSet.setParams(parameters, null, ProgramReport.DEFAULT_ORDER_STRING);
 			
 			ReportType type = ProgramReport.progressReportTypeInstance();
 			
 			t = progressReportService.findAll(searchParam, parameters);
 			return new ResponseEntity<>(t, HttpStatus.OK);			
 			
 		} catch (Exception e) {
 			e.printStackTrace();
 			LOG.error("error : " + e.getMessage());
 			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
 		}
 	}
	
	@RequestMapping(method = RequestMethod.POST)
	@ResponseStatus(value = HttpStatus.OK)
	public ProgramReport save(@RequestBody ProgramReport programReport) {

		ReportType reportType = programReport.getReportType();
		boolean isProgress = programReport.isProgressType(reportType);
		if (isProgress) { // 중간보고서만
			progressReportService.saveAndChangeProgramStatus(programReport);
		}
		return programReport;
	}

	@PutMapping
	public ProgramReport update(@RequestBody ProgramReport programReport) {
		return progressReportService.update(programReport);

	}

	@RequestMapping(method = RequestMethod.DELETE)
	@ResponseStatus(value = HttpStatus.OK)
	public boolean delete(@RequestBody Long seq) {
		progressReportService.delete(seq);
		return true;

	}

	@RequestMapping(method = RequestMethod.GET, value = "/{seq}")
	@ResponseStatus(value = HttpStatus.OK)
	public ProgramReport getReport(@PathVariable final Long seq) {
		Assert.notNull(seq, "report seq is not be null");
		ProgramReport programReport = progressReportService.findOne(seq);
		Assert.notNull(programReport, "programReport is null");
		programReport.summaryCosts();
		return programReport;
	}

	@RequestMapping(method = RequestMethod.GET, value = "/degree")
	@ResponseStatus(value = HttpStatus.OK)
	public Integer maxDegree(final Program program) {

		Integer result = progressReportService.maxDegree(program);
		return result;
	}

	@RequestMapping(method = RequestMethod.GET, value = "/check")
	@ResponseStatus(value = HttpStatus.OK)
	public boolean checkStatus(@RequestParam("programSeq") final String programSeq) {
		return progressReportService.checkStatus(Long.parseLong(programSeq));
	}

	@RequestMapping(method = RequestMethod.GET, value = "/modify")
	@ResponseStatus(value = HttpStatus.OK)
	public boolean canDelete(@RequestParam("seq") final String seq) {
		Assert.notNull(seq, "seq is null");
		return progressReportService.canModify(Long.parseLong(seq));
	}

	
	//사용안함
	/*
	@RequestMapping(method = RequestMethod.GET, value = "/download")
	@ResponseStatus(HttpStatus.OK)
	@Produces("application/vnd.ms-excel")
	public ResponseEntity<Resource> download(@RequestParam Map<String, String> params, Pageable pageable,
			HttpServletRequest request) {

		Integer pageNum;
		pageNum = pageable.getPageNumber();

		if (pageNum > 0)
			pageNum--;
		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
		ReportType reportType = ReportType.PROGRESS;
		Specification<ProgramReport> programReportSpecification = CommonSpec.getReportSpecification(params, reportType);

		List<ProgramReport> programReports = progressReportService.downloadList(programReportSpecification, pageable);
		List<ProgramReportView> programReportViews = programReports.stream().map(ProgramReport::toView)
				.collect(Collectors.toList());

		ResponseEntity<Resource> result = null;

		if (programReportViews.size() != 0) {
			ExcelHeader headers = new ExcelHeader(ProgramReportView.excelHeaders());
			Writer<ProgramReportView> excelWriter = new StreamingWriter(headers);
			excelWriter.write(programReportViews);

			FileSaver saver = new FileSaver((StreamingWriter) excelWriter);
			String filePath = propFilePath.getExcelTemp() + File.separator + REPORT_LIST_FILE + "_"
					+ (new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date())) + ".xlsx";
			saver.write(new ExcelPath(filePath));

			CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
			result = commonExcelUtil.getResourceResponseEntity(request, filePath);
		}
		return result;

	}
	*/
}
