package com.chonnam.clu.program.repositories;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.repositories.custom.ProgressReportRepositoryCustom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProgressReportRepository extends JpaRepository<ProgramReport,Long>, ProgressReportRepositoryCustom, CustomRepository<ProgramReport,Long>, JpaSpecificationExecutor<ProgramReport> {


    Page<ProgramReport> findByReportType(Specification<ProgramReport> programReportSepcification, Pageable pageable, ReportType reportType);

    @Query(value = "SELECT COALESCE(MAX(pr.degree),0) FROM ProgramReport as pr where pr.program.seq =:seq",nativeQuery = false)
    Integer maxDegree(@Param("seq") Long seq);

    public boolean existsByProgramSeqAndDegreeAndReportType(Long programSeq,int degree,ReportType reportType);

    ProgramReport findByProgramSeqAndDegreeAndReportType(Long programSeq,int degree,ReportType reportType);

}
