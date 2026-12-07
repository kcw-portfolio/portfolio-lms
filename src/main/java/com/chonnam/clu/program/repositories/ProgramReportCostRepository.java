package com.chonnam.clu.program.repositories;

import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ProgramReportCost;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

public interface ProgramReportCostRepository extends JpaRepository<ProgramReportCost,Long>{

    @Transactional
    void deleteByProgramReport(ProgramReport programReport);
}
