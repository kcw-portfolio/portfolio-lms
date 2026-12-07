package com.chonnam.clu.program.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chonnam.clu.program.models.views.ProgramView;
import com.chonnam.clu.program.repositories.custom.ProgramIndivisualViewRepositoryCustom;

public interface ProgramIndivisualViewRepository extends JpaRepository<ProgramView, Long>, ProgramIndivisualViewRepositoryCustom , CustomRepository<ProgramView, Long> {
	
	public List<ProgramView> findByProgramSeq(Long programSeq);
	
	public List<ProgramView> findByProgramCode(String programCode);
}
