package com.chonnam.clu.file.repositories;



import com.chonnam.clu.file.models.ProgramReportFile;
import com.chonnam.clu.program.repositories.CustomRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;

public interface ProgramReportFileRepository extends FileAuditableRepository<ProgramReportFile>,
        JpaRepository<ProgramReportFile, Long>, CustomRepository<ProgramReportFile, Long> {


    @Transactional
    @Modifying
    @Query(" delete ProgramReportFile prf where prf.seq in :seqList ")
    public void delete(@Param("seqList") List<Long> seqList);
}
