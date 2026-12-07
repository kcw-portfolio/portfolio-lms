package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.ReportFile;
import com.chonnam.clu.program.repositories.CustomRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;

public interface ReportFileRepository extends FileAuditableRepository<ReportFile>
        , JpaRepository<ReportFile, Long>, CustomRepository<ReportFile, Long> {
	
	public ReportFile findBySeq(Long seq);
	
	// 보도 자료실  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete ReportFile rf where rf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 보도 자료실 파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete ReportFile rf where rf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
}
