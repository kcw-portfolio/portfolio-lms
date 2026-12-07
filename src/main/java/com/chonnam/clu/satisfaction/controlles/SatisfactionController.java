package com.chonnam.clu.satisfaction.controlles;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.services.ProgramApplyService;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.satisfaction.services.SatisfactionService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/satisfaction")
public class SatisfactionController {
    private final Logger LOG = LogManager.getLogger(SatisfactionController.class);

    @Autowired
    SatisfactionService satisfactionService;

    @Autowired
    private ProgramApplyService programApplyService;

    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping()
    public <T> ResponseEntity<?> findAll(@RequestParam Map<String, String> parameters){
    	T t = null;
    	SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
    	try {
    		searchParam = searchParameterSet.setParams(parameters, null, Satisfaction.DEFAULT_ORDER_STRING);
			
			t = satisfactionService.findAll(parameters);
			
			int paging = 0;
			if (searchParam != null && searchParam.getLimit() != null && !"".equals(searchParam.getLimit())) {
				paging = 1;
			}

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}
			
			String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Satisfaction.DEFAULT_FILTER : filter,
					paging);
			return new ResponseEntity<>(filterJsonString, HttpStatus.OK);			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }

    @IsAuth(isAuth = Auth.AUTH)
    @PostMapping()
    public Satisfaction save(HttpServletRequest req, @RequestBody Satisfaction satisfaction){
        return satisfactionService.save(satisfaction);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/{programApplySeq}")
    public <T> ResponseEntity<?> findOneBySeq(@PathVariable Long programApplySeq) {
        //return satisfactionService.findOneByProgramApplySeq(programApplySeq);
    	
    	try {
	    	T t = null;
	    	t = (T) satisfactionService.findOneByProgramApplySeq(programApplySeq);
	    	int paging = 0;
	    	String filter = null;
	    	String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Satisfaction.DEFAULT_FILTER : filter,
					paging);
	    	
	    	return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }
    
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/students/{studentSeq}")
    public <T> ResponseEntity<?>  findListByStudentSeq(@PathVariable Long studentSeq) {
        //return satisfactionService.findListByStudentSeq(studentSeq);
    	try {
	    	T t = null;
	    	t = (T) satisfactionService.findListByStudentSeq(studentSeq);
	    	int paging = 0;
	    	String filter = null;
	    	String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Satisfaction.DEFAULT_FILTER : filter,
					paging);
	    	
	    	return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }
    
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/programs/{programSeq}")
    public <T> ResponseEntity<?> findListByProgramSeq(@PathVariable Long programSeq) {
    	
    	//return satisfactionService.findListByProgramSeq(programSeq);
    	try {
	    	T t = null;
	    	t = (T) satisfactionService.findListByProgramSeq(programSeq);
	    	int paging = 0;
	    	String filter = null;
	    	String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Satisfaction.DEFAULT_FILTER : filter,
					paging);
	    	
	    	return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }
    
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/programs/{programSeq}/students/{studentSeq}")
    public <T> ResponseEntity<?> findListByProgramSeqAndStudentSeq(@PathVariable Long programSeq, @PathVariable Long studentSeq) {
        //return satisfactionService.findListByProgramSeqAndStudentSeq(programSeq, studentSeq);
        
        try {
	    	T t = null;
	    	t = (T) satisfactionService.findListByProgramSeqAndStudentSeq(programSeq, studentSeq);
	    	int paging = 0;
	    	String filter = null;
	    	String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Satisfaction.DEFAULT_FILTER : filter,
					paging);
	    	
	    	return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }

    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/{programSeq}/students/{studentSeq}")
    public boolean satisfiedIsSubmitted(@PathVariable Long programSeq, @PathVariable Long studentSeq) {

        return programApplyService.satisfiedIsSubmitted(programSeq,studentSeq);

    }
    
    //전체 통계 목록 조회
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/statistics")
    public <T> ResponseEntity<?> findStatistics(@RequestParam Map<String, String> parameters) {
    	
    	//return satisfactionService.findListByProgramSeq(programSeq);
    	SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
    	try {
    		searchParam = searchParameterSet.setParams(parameters, null, Program.DEFAULT_ORDER_STRING);
	    	t = (T) satisfactionService.findStatistics(searchParam, parameters);

	    	return new ResponseEntity<Object>(t, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }
    
    //프로그램별 통계 상세 조회
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/statistics/programs/{programSeq}")
    public <T> ResponseEntity<?> findStatisticsByProgramSeq(@PathVariable Long programSeq) {
    	
    	//return satisfactionService.findListByProgramSeq(programSeq);
    	
		T t = null;
    	try {
    		t = (T) satisfactionService.findStatisticsByProgramSeq(programSeq);
	    	
	    	return new ResponseEntity<Object>(t, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }

    //프로그램별+학생별 통계 상세 조회
    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/statistics/programs/{programSeq}/students/{studentSeq}")
    public <T> ResponseEntity<?> findStatisticsByProgramSeqAndStudentSeq(@PathVariable Long programSeq, @PathVariable Long studentSeq) {
    	
    	//return satisfactionService.findListByProgramSeq(programSeq);
    	
		T t = null;
    	try {
    		t = (T) satisfactionService.findStatisticsByProgramSeqAndStudentSeq(programSeq, studentSeq);
	    	
	    	return new ResponseEntity<Object>(t, HttpStatus.OK);

    	} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Satisfaction error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
    }

}
