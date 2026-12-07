package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.ProgramReportFile;
import com.chonnam.clu.file.models.ProgramReportResultFile;
import com.chonnam.clu.program.repositories.CustomRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;

public interface ProgramReportResultRepository extends JpaRepository<ProgramReportResultFile,Long>,
        FileAuditableRepository<ProgramReportResultFile>, CustomRepository<ProgramReportResultFile, Long> {

    @Transactional
    @Modifying
    @Query(" delete ProgramReportResultFile prrf where prrf.seq in :seqList ")
    public void delete(@Param("seqList") List<Long> seqList);
}
