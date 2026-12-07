package com.chonnam.clu.program.services;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.utils.SearchParam;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface CompleteReportService {

    ProgramReport save(ProgramReport programReport);
    ProgramReport update(ProgramReport programReport);
    Map<String,Object> findAllBefore(Specification<ProgramReport> programReportSpecification, Pageable pageable);
    public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
    void refresh(ProgramReport programReport);
    ProgramReport findOne(Long seq);
    void delete(Long seq);
    boolean checkStatus(Long programSeq);
    ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq, int degree, ReportType reportType);
    boolean existsReport(Long programSeq);
    boolean isActivityStatus(Long programSeq);
    List<ProgramReport> downloadList(Specification<ProgramReport> programReportSpecification, Pageable pageable);
}
