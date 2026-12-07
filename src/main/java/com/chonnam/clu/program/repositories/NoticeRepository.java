package com.chonnam.clu.program.repositories;

import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.program.repositories.custom.NoticeRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;

public interface NoticeRepository extends JpaRepository<Notice, Long>, NoticeRepositoryCustom , CustomRepository<Notice, Long>, JpaSpecificationExecutor<Notice> {
	
	public Notice findBySeq(Long seq);
	
	public Notice findById(String id);

	// 공지사항 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Notice n where n.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	// 공지사항 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Notice n where n.seq =:seq ")
	public void delete(@Param("seq") Long seq);

}
