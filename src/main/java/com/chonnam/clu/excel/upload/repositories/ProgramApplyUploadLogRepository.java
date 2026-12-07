package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramApplyUploadLog;
import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramApplyUploadLogRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface ProgramApplyUploadLogRepository extends JpaRepository<ProgramApplyUploadLog, Long>, ProgramApplyUploadLogRepositoryCustom , CustomRepository<ProgramApplyUploadLog, Long> {
	
	
	// 프로그램 신청 업로드 로그  사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramApplyUploadLog paul set paul.useClass=0 where paul.seq in :seqList ")
	public void update(@Param("seqList") List<Long> seqList);
	
	// 프로그램 신청 업로드 로그  사용여부(1:사용) 인것 전체 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update ProgramApplyUploadLog paul set paul.useClass=0  where paul.useClass=1")
	public void updateAll();
	
	// 프로그램 신청 업로드 로그 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramApplyUploadLog paul where paul.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
