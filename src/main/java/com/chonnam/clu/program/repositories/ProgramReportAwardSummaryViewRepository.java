package com.chonnam.clu.program.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chonnam.clu.program.models.views.ProgramReportAwardSummaryView;
import com.chonnam.clu.program.repositories.custom.ProgramReportAwardSummaryViewRepositoryCustom;

public interface ProgramReportAwardSummaryViewRepository extends JpaRepository<ProgramReportAwardSummaryView, Long>, ProgramReportAwardSummaryViewRepositoryCustom , CustomRepository<ProgramReportAwardSummaryView, Long> {
	
	public List<ProgramReportAwardSummaryView> findByProgramSeq(Long programSeq);
	
	public List<ProgramReportAwardSummaryView> findByProgramCode(String programCode);
}
