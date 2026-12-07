package com.chonnam.clu.program.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.repositories.custom.JobLogRepositoryCustom;

public interface JobLogRepository extends JpaRepository<JobLog, Long>, JobLogRepositoryCustom , CustomRepository<JobLog, Long>, JpaSpecificationExecutor<JobLog> {

	public JobLog findBySeq(Long seq);
}
