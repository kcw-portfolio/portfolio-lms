package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramApplyUpload;
import com.chonnam.clu.excel.upload.models.ProgramMappingUpload;
import com.chonnam.clu.excel.upload.models.StudentUpload;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramMappingUploadRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramMappingUploadRepository extends JpaRepository<ProgramMappingUpload, Long>, ProgramMappingUploadRepositoryCustom , CustomRepository<ProgramMappingUpload, Long> {
	
	@Query(" select pmu from ProgramMappingUpload pmu where pmu.newProgramCode =:newProgramCode ")
	public ProgramMappingUpload findByNewProgramCode(String newProgramCode);
	
	// ProgramMapping 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramMappingUpload pmu where pmu.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
