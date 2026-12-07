package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramUploadRepositoryCustom;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramUploadRepository extends JpaRepository<ProgramUpload, Long>, ProgramUploadRepositoryCustom , CustomRepository<ProgramUpload, Long> {

	public ProgramUpload findById(String id);
	
	public ProgramUpload findByNewProgramCode(String newProgramCode);
	
	public ProgramUpload findByName(String name);
	
	// 프로그램 업로드 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramUpload pm where pm.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
