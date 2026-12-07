package com.chonnam.clu.program.repositories;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.repositories.custom.CompleteReportRepositoryCustom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CompleteReportRepository extends CompleteReportRepositoryCustom, JpaRepository<ProgramReport,Long> , CustomRepository<ProgramReport,Long>, JpaSpecificationExecutor<ProgramReport> {
    ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq, int degree, ReportType reportType);
}
