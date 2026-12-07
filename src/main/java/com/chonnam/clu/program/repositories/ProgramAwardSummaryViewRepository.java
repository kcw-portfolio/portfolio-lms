package com.chonnam.clu.program.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chonnam.clu.program.models.views.ProgramAwardSummaryView;
import com.chonnam.clu.program.repositories.custom.ProgramAwardSummaryViewRepositoryCustom;

public interface ProgramAwardSummaryViewRepository extends JpaRepository<ProgramAwardSummaryView, Long>, ProgramAwardSummaryViewRepositoryCustom , CustomRepository<ProgramAwardSummaryView, Long> {
	
	public List<ProgramAwardSummaryView> findByProgramSeq(Long programSeq);
	
	public List<ProgramAwardSummaryView> findByProgramCode(String programCode);
}
