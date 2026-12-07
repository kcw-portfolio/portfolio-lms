package com.chonnam.clu.excel.upload.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.models.StudentUploadLog;
import com.chonnam.clu.excel.upload.repositories.custom.StudentUploadLogRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;


public interface StudentUploadLogRepository extends JpaRepository<StudentUploadLog, Long>, StudentUploadLogRepositoryCustom , CustomRepository<StudentUploadLog, Long> {

	public StudentUploadLog findById(String id);
	
	public StudentUploadLog findByName(String name);
	
	
	// 학생 업로드 로그 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update StudentUploadLog sul set sul.useClass=0 where sul.seq in :seqList ")
	public void update(@Param("seqList") List<Long> seqList);
	
	// 학생 업로드 로그 사용여부(1:사용) 인것 전체 사용여부(0:사용안함) 으로 업데이트 
	@Transactional
	@Modifying
	@Query(" update StudentUploadLog sul set sul.useClass=0  where sul.useClass=1")
	public void updateAll();
	
	
	// 학생 업로드 로그  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete StudentUploadLog sul where sul.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
