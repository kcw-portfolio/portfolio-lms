package com.chonnam.clu.program.services;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.utils.SearchParam;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Map;


public interface ProgressReportService {

    ProgramReport save(ProgramReport programReport);
    ProgramReport update(ProgramReport programReport);
    Map<String,Object> findAllBefore(Specification<ProgramReport> programReportSpecification,Pageable pageable);
    public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
    void refresh(ProgramReport programReport);
    ProgramReport findOne(Long seq);
    void delete(Long seq);
    Integer maxDegree(Program program);
    boolean existsByProgramSeqAndDegreeAndReportType(Long programSeq, int degree, ReportType reportType);
    ProgramReport saveAndChangeProgramStatus(ProgramReport programReport);
    boolean checkStatus(Long programSeq);
    ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq,int degree,ReportType reportType);
    boolean canModify(Long seq);
    List<ProgramReport> downloadList(Specification<ProgramReport> programReportSpecification,Pageable pageable);
}
