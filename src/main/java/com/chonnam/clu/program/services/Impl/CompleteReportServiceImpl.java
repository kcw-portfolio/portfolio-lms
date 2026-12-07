package com.chonnam.clu.program.services.Impl;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.repositories.CompleteReportRepository;
import com.chonnam.clu.program.repositories.ProgressReportRepository;
import com.chonnam.clu.program.services.CompleteReportService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.ProgressReportService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

    @Service
    @Transactional
    public class CompleteReportServiceImpl implements CompleteReportService {

        @Autowired
        private CompleteReportRepository completeReportDAO;

        @Autowired
        private ProgramService programService;
        
        @Autowired
        private CompleteReportRepository completeReportRepository;


        @Override
        public ProgramReport save(ProgramReport programReport) {
            programReport =  completeReportDAO.save(programReport);
            Program program = programService.findById(programReport.getProgram().getSeq());
            program.statusToComplete();
            programService.updateStatus(program);
            return programReport;
        }


        @Override
        public ProgramReport update(ProgramReport programReport) {
            UpdateUtil updateUtil = new UpdateUtil();
            ProgramReport pr = completeReportDAO.findById(programReport.getSeq()).orElse(null);
            if(nonNull(pr)){
                updateUtil.copyNonNullProperties(programReport,pr);
            }
            return completeReportDAO.save(pr);

        }

        @Transactional
        @Override
        public Map<String,Object> findAllBefore(Specification<ProgramReport> programReportSpecification, Pageable pageable) {

            Page<ProgramReport> pageProgramReports =  completeReportDAO.findAll(programReportSpecification,pageable);
            Map<String,Object> responseMap  = new HashMap<>();

            responseMap.put("total",pageProgramReports.getTotalElements());
            responseMap.put("data",pageProgramReports.getContent());
            return responseMap;
        }
        
        @Override
    	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
    		T t = completeReportRepository.findAll(searchParam, parameters);
    		return t;
    	}

        @Override
        public ProgramReport findOne(Long seq) {
            ProgramReport report =  completeReportDAO.findById(seq).orElse(null);
            report.summaryCosts();
            return report;
        }

        @Override
        public void refresh(ProgramReport programReport) {
            completeReportDAO.refresh(programReport);
        }


        @Override
        public void delete(Long seq) {
            Optional<ProgramReport> maybeReport = completeReportDAO.findById(seq);
            maybeReport.ifPresent(x->completeReportDAO.delete(x));
        }


        @Override
        @Transactional
        public boolean checkStatus(Long programSeq) {
            ReportType type = ProgramReport.completeReportTypeInstance();
            ProgramReport programReport = findByProgramSeqAndDegreeAndReportType(programSeq,ProgramReport.LAST_DEGREE(),type);
            Program program = programService.findById(programSeq);

            if (nonNull(programReport)) {
                return programReport.checkStatus();
            }
            else{
                return program.checkStatus();
            }
        }


        @Override
        public ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq, int degree, ReportType reportType) {
            return completeReportDAO.findByProgramSeqAndDegreeAndReportType(programSeq,degree,reportType);
        }

        @Override
        public boolean existsReport(Long programSeq) {
            ReportType type = ProgramReport.completeReportTypeInstance();
            ProgramReport programReport = findByProgramSeqAndDegreeAndReportType(programSeq,ProgramReport.LAST_DEGREE(),type);
            if(isNull(programReport)){
                return false;
            }else {
                return true;
            }
        }

        @Override
        public boolean isActivityStatus(Long programSeq) {
            Program program = programService.findById(programSeq);
            Assert.notNull(program,"could not have founded program");
            return program.checkStatus();
        };

        @Override
        public List<ProgramReport> downloadList(Specification<ProgramReport> programReportSpecification, Pageable pageable) {
            Page<ProgramReport> pageProgramReports =  completeReportDAO.findAll(programReportSpecification,pageable);
            return pageProgramReports.getContent();
        }
    }



