package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramApplyUpload;
import com.chonnam.clu.excel.upload.models.ProgramMappingUploadLog;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramMappingUploadLogRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramMappingUploadLogRepository extends JpaRepository<ProgramMappingUploadLog, Long>, ProgramMappingUploadLogRepositoryCustom , CustomRepository<ProgramMappingUploadLog, Long> {


	// ProgramMapping 업로드 로그  사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramMappingUploadLog pmul set pmul.useClass=0 where pmul.seq in :seqList ")
	public void update(@Param("seqList") List<Long> seqList);
	
	// ProgramMapping 업로드 로그 사용여부(1:사용) 인것 전체 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramMappingUploadLog pmul set pmul.useClass=0  where pmul.useClass=1")
	public void updateAll();
			
	// ProgramMapping 업로드 로그 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramMappingUploadLog pmul where pmul.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
