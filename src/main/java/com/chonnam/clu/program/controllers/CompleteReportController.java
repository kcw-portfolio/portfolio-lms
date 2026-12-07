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
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.services.CompleteReportService;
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
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Produces;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

@RestController
@RequestMapping("/api/programs/reports/completereports")
public class CompleteReportController {


    /* 최종보고서 */
    @Autowired
    private CompleteReportService completeReportService;


    @Autowired
    private FilePathProperties propFilePath;

    final String REPORT_LIST_FILE = "프로그램 보고서 목록";

    private Logger LOG = LogManager.getLogger(CompleteReportController.class);


    /*
    @RequestMapping(method = RequestMethod.GET)
    @ResponseStatus(value = HttpStatus.OK)
    public Map<String,Object> findAllBefore(@RequestParam Map<String,String> params, Pageable pageable){
        Integer pageNum;
        pageNum = pageable.getPageNumber();

        if(pageNum > 0)
            pageNum--;
        pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
        ReportType type = ProgramReport.completeReportTypeInstance();
        LOG.info("type: "+type.toString());
        Specification<ProgramReport> programReportSpecification = CommonSpec.getReportSpecification(params,type);

        return completeReportService.findAllBefore(programReportSpecification,pageable);

    };
    */
    
    //프로그램 중간 보고서 목록 조회
   	@GetMapping()
   	public <T> ResponseEntity<?> findAll(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
   		SearchParam searchParam = null;
   		SearchParameterSet searchParameterSet = new SearchParameterSet();
   		T t = null;
   		try {

   			searchParam = searchParameterSet.setParams(parameters, null, ProgramReport.DEFAULT_ORDER_STRING);
   			
   			ReportType type = ProgramReport.completeReportTypeInstance();
 			t = completeReportService.findAll(searchParam, parameters);
   			return new ResponseEntity<>(t, HttpStatus.OK);			
   			
   		} catch (Exception e) {
   			e.printStackTrace();
   			LOG.error("error : " + e.getMessage());
   			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
   		}
   	}

    @RequestMapping(method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.OK)
    public ProgramReport save(@RequestBody ProgramReport programReport){

        programReport.completeReportDegree();
        ReportType type = ProgramReport.completeReportTypeInstance();
        if(isNull(programReport.getReportType())){
            programReport.setReportType(type);
        }else{
            programReport = completeReportService.save(programReport);
        }

        return programReport;
    }

    @RequestMapping(method = RequestMethod.PUT)
    @ResponseStatus(value = HttpStatus.OK)
    public ProgramReport update(@RequestBody ProgramReport programReport){
        return completeReportService.update(programReport);
    };

    @RequestMapping(method = RequestMethod.DELETE)
    @ResponseStatus(value = HttpStatus.OK)
    public boolean delete(@RequestBody Long seq){
        completeReportService.delete(seq);
        return true;

    }

    @RequestMapping(method = RequestMethod.GET,value ="/{seq}")
    @ResponseStatus(value = HttpStatus.OK)
    public ProgramReport getReport(@PathVariable final Long seq){
        return completeReportService.findOne(seq);
    }

    @RequestMapping(method = RequestMethod.GET,value="/check")
    @ResponseStatus(value = HttpStatus.OK)
    public boolean checkStatus(@RequestParam("programSeq")final String programSeq){
        return completeReportService.checkStatus(Long.parseLong(programSeq));
    };

    @RequestMapping(method = RequestMethod.GET,value = "/exists")
    @ResponseStatus(value = HttpStatus.OK)
    public boolean existsReport(@RequestParam("programSeq") final String programSeq){
        return completeReportService.existsReport(Long.parseLong(programSeq));
    }

    @RequestMapping(method = RequestMethod.GET,value = "/status")
    @ResponseStatus(value = HttpStatus.OK)
    public boolean isActivityStatus(@RequestParam("programSeq") final String programSeq){
        return completeReportService.isActivityStatus(Long.parseLong(programSeq));
    }


    //사용안함
    /*
    @RequestMapping(method = RequestMethod.GET, value = "/download")
    @ResponseStatus(HttpStatus.OK)
    @Produces("application/vnd.ms-excel")
    public ResponseEntity<Resource> download(@RequestParam Map<String, String> params, Pageable pageable, HttpServletRequest request) {

        Integer pageNum;
        pageNum = pageable.getPageNumber();

        if (pageNum > 0)
            pageNum--;
        pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());

        ReportType reportType = ReportType.COMPLETE;
        Specification<ProgramReport> programReportSpecification = CommonSpec.getReportSpecification(params, reportType);
        

        List<ProgramReport> programReports = completeReportService.downloadList(programReportSpecification, pageable);
        List<ProgramReportView> programReportViews = programReports.stream().map(ProgramReport::toView).collect(Collectors.toList());

        ResponseEntity<Resource> result = null;

        if (programReportViews.size() != 0) {
        	
            ExcelHeader headers = new ExcelHeader(ProgramReportView.excelHeaders());
            Writer<ProgramReportView> excelWriter = new StreamingWriter(headers);
            excelWriter.write(programReportViews);

            FileSaver saver = new FileSaver((StreamingWriter) excelWriter);
            String filePath = propFilePath.getExcelTemp() + File.separator + REPORT_LIST_FILE + "_" + (new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date())) + ".xlsx";
            saver.write(new ExcelPath(filePath));

            CommonExcelUtil commonExcelUtil = new CommonExcelUtil();
            result = commonExcelUtil.getResourceResponseEntity(request, filePath);
        }
        return result;
    }
    */


}
