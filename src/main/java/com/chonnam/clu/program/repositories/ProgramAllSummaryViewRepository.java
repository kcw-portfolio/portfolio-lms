package com.chonnam.clu.program.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chonnam.clu.program.models.views.ProgramAllSummaryView;
import com.chonnam.clu.program.repositories.custom.ProgramAllSummaryViewRepositoryCustom;

public interface ProgramAllSummaryViewRepository extends JpaRepository<ProgramAllSummaryView, Long>, ProgramAllSummaryViewRepositoryCustom , CustomRepository<ProgramAllSummaryView, Long> {
	
	public List<ProgramAllSummaryView> findByProgramSeq(Long programSeq);
	
	public List<ProgramAllSummaryView> findByProgramCode(String programCode);
}
