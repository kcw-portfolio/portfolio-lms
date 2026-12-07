package com.chonnam.clu.program.services.Impl;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.repositories.ProgressReportRepository;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.ProgressReportService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import org.apache.juli.logging.LogFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.PersistenceException;
import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.Objects.nonNull;

@Service
public class ProgressReportServiceImpl implements ProgressReportService {


    private static Logger LOG = LogManager.getLogger(ProgressReportServiceImpl.class);

    @Autowired
    private ProgressReportRepository progressReportDAO;

    @Autowired
    private ProgramService programService;
    
    @Autowired
    private ProgressReportRepository progressReportRepository;

    @Override
    public ProgramReport save(ProgramReport programReport) {
        return progressReportDAO.save(programReport);
    }

    @Override
    public ProgramReport update(ProgramReport programReport) {
        UpdateUtil updateUtil = new UpdateUtil();
        ProgramReport pr = progressReportDAO.findById(programReport.getSeq()).orElse(null);
        if(nonNull(pr)){
            updateUtil.copyNonNullProperties(programReport,pr);
        }
        return progressReportDAO.save(pr);

    }

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = progressReportRepository.findAll(searchParam, parameters);
		return t;
	}
	
    @Transactional
    @Override
    public Map<String,Object> findAllBefore(Specification<ProgramReport> programReportSpecification,Pageable pageable) {

        Page<ProgramReport> pageProgramReports =  progressReportDAO.findAll(programReportSpecification,pageable);
        Map<String,Object> responseMap  = new HashMap<>();

        responseMap.put("total",pageProgramReports.getTotalElements());
        responseMap.put("data",pageProgramReports.getContent());
        return responseMap;
    }

    @Override
    public List<ProgramReport> downloadList(Specification<ProgramReport> programReportSpecification, Pageable pageable) {
        Page<ProgramReport> pageProgramReports =  progressReportDAO.findAll(programReportSpecification,pageable);
        return pageProgramReports.getContent();
    }

    @Override
    public ProgramReport findOne(Long seq) {
        return progressReportDAO.findById(seq).orElse(null);
    }

    @Override
    public void refresh(ProgramReport programReport) {
        progressReportDAO.refresh(programReport);
    }


    @Override
    public void delete(Long seq) {
        Optional<ProgramReport> maybeReport = progressReportDAO.findById(seq);
        maybeReport.ifPresent(x->progressReportDAO.delete(x));
    }

    @Override
    public Integer maxDegree(Program program) {
        return progressReportDAO.maxDegree(program.getSeq());
    }

    @Override
    public boolean existsByProgramSeqAndDegreeAndReportType(Long programSeq, int degree,ReportType reportType) {
        return progressReportDAO.existsByProgramSeqAndDegreeAndReportType(programSeq,degree,reportType);
    }

    @Transactional
    @Override
    public ProgramReport saveAndChangeProgramStatus(ProgramReport programReport) {

        Long programSeq = programReport.getProgram().getSeq();
        boolean exists = existsByProgramSeqAndDegreeAndReportType(programSeq,ProgramReport.FIRST_DEGREE(),programReport.getReportType());
        if(!exists){ // 첫번째 차수 보고서가 없을 경우 .
            //save And programStatus change
            programReport = save(programReport.toPossibleModify());
            Program program = programService.findById(programSeq);
            programService.updateStatus( program.statusToProgress());
        }else{
            ProgramReport previousReport = findByProgramSeqAndDegreeAndReportType(programSeq,programReport.previousDegree(),programReport.getReportType());
            previousReport = save(previousReport.toImpossibleModify());
            programReport = save(programReport.toPossibleModify());

        }

        return programReport;

    }

    @Override
    @Transactional
    public boolean checkStatus(Long programSeq) {

        boolean result;
        ReportType type = ProgramReport.progressReportTypeInstance();
        boolean exists = existsByProgramSeqAndDegreeAndReportType(programSeq,ProgramReport.FIRST_DEGREE(),type);
        if(exists){

            ProgramReport programReport = findByProgramSeqAndDegreeAndReportType(programSeq,ProgramReport.FIRST_DEGREE(),type);
            Program program = programReport.getProgram();
            result = program.getProgramStatus() == 12;

        }else{
            Program program = programService.findById(programSeq);
            result = program.getProgramStatus() == 5;
        }
        return result;
    }

    @Transactional
    @Override
    public ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq, int degree, ReportType reportType) {
        return progressReportDAO.findByProgramSeqAndDegreeAndReportType(programSeq,degree,reportType);
    }

    @Override
    public boolean canModify(Long seq) {
        ProgramReport programReport = progressReportDAO.findById(seq).orElse(null);
        return programReport.canIModify();
    }
}
