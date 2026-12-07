package com.chonnam.clu.program.repositories;

import com.chonnam.clu.program.models.Report;
import com.chonnam.clu.program.repositories.custom.ReportRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long>, ReportRepositoryCustom, CustomRepository<Report, Long>, JpaSpecificationExecutor<Report> {
	
	public Report findBySeq(Long seq);
	
	public Report findById(String id);

	// 보도 자료실 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Report r where r.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	// 보도 자료실 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Report r where r.seq =:seq ")
	public void delete(@Param("seq") Long seq);

}
