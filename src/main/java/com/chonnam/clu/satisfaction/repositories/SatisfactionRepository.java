package com.chonnam.clu.satisfaction.repositories;

import com.chonnam.clu.program.repositories.CustomRepository;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.satisfaction.repositories.custom.SatisfactionRepositoryCustom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SatisfactionRepository extends CustomRepository<Satisfaction, Long>, 
        JpaRepository<Satisfaction, Long>, SatisfactionRepositoryCustom {

    List<Satisfaction> findByProgramApplySeq(Long seq);

    Satisfaction findBySeq(Long seq);
    
    @Query(" select s from Satisfaction s where s.programApply.seq =:programApplySeq ")
    public Satisfaction findListByProgramApplySeq(Long programApplySeq);
    
    @Query(" select s from Satisfaction s where s.programApply.student.seq =:studentSeq order by s.seq ")
    public List<Satisfaction> findListByStudentSeq(Long studentSeq);
    
    @Query(" select s from Satisfaction s where s.programApply.program.seq =:programSeq order by s.seq ")
    public List<Satisfaction> findListByProgramSeq(Long programSeq);
    
    @Query(" select s from Satisfaction s where s.programApply.program.seq =:programSeq and s.programApply.student.seq =:studentSeq order by s.seq ")
    public Satisfaction findListByProgramSeqAndStudentSeq(Long programSeq, Long studentSeq);
    
}
