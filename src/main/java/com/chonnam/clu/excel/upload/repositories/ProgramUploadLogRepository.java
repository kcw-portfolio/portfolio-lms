package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramUploadLog;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramUploadLogRepositoryCustom;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramUploadLogRepository extends JpaRepository<ProgramUploadLog, Long>, ProgramUploadLogRepositoryCustom , CustomRepository<ProgramUploadLog, Long> {

	public ProgramUploadLog findById(String id);
	
	public ProgramUploadLog findByName(String name);
	
	// 프로그램 업로드 로그 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramUploadLog pul set pul.useClass=0 where pul.seq in :seqList ")
	public void update(@Param("seqList") List<Long> seqList);
	
	// 프로그램 업로드 로그 사용여부(1:사용) 인것 전체 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramUploadLog pul set pul.useClass=0  where pul.useClass=1")
	public void updateAll();
	
	// 프로그램 업로드 로그 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramUploadLog pm where pm.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
