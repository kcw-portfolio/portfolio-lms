package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramApplyUpload;
import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramApplyUploadRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramApplyUploadRepository extends JpaRepository<ProgramApplyUpload, Long>, ProgramApplyUploadRepositoryCustom , CustomRepository<ProgramApplyUpload, Long> {
	
	// 직원 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramApplyUpload pm where pm.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
