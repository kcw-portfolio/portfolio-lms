package com.chonnam.clu.satisfaction.repositories.Impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.repositories.Impl.StudentRepositoryImpl;
import com.chonnam.clu.satisfaction.repositories.custom.SatisfactionRepositoryCustom;

public class SatisfactionRepositoryImpl implements SatisfactionRepositoryCustom {
	
	private final Logger LOG = LogManager.getLogger(StudentRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public List<Object[]> findStatisticsDetailByProgramSeq(Long programSeq){		
		String sql = " select x.name, x.seq, x.no, x.content, x.satisfaction_count \n";
		sql +="             , x.satisfaction_num_5, x.satisfaction_percent_5, x.satisfaction_num_4, x.satisfaction_percent_4 \n";
		sql +="             , x.satisfaction_num_3, x.satisfaction_percent_3, x.satisfaction_num_2, x.satisfaction_percent_2 \n";
		sql +="             , x.satisfaction_num_1, x.satisfaction_percent_1, x.Average_Ponnt \n";
		sql +="        from \n";
		
		//개별 부분 쿼리
		sql +="        (select p.name, p.seq, sd.no, sd.content  \n";
		sql +="              , COALESCE(COUNT(satisfaction_num),0) satisfaction_count \n";
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END ),0) satisfaction_num_5 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_5 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END ),0) satisfaction_num_4 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_4 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END ),0) satisfaction_num_3 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_3 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END ),0) satisfaction_num_2 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_2 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END ),0) satisfaction_num_1 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_1 \n";		
		sql +="              , ROUND(COALESCE(SUM(satisfaction_num)\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,0),2) Average_Ponnt \n";
		sql +="        from satisfaction_detail sd, satisfaction sa, programapply pa, program p \n";
		sql +="        where sd.satisfaction_seq=sa.seq \n";
		sql +="        and sa.programapply_seq = pa.seq \n";
		sql +="        and pa.program_seq=p.seq \n";
		if( programSeq != null) {
			sql +="    and pa.program_seq = :programSeq \n";
		}
		sql +=" group by pa.program_seq,p.name, p.seq, sd.no, sd.content  \n";
		
		//합계 부분 쿼리
		sql +=" union all  \n";		
		sql +="        select p.name, p.seq, 999 \"no\", '' \"content\"  \n";
		sql +="              , COALESCE(COUNT(satisfaction_num),0) satisfaction_count \n";
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END ),0) satisfaction_num_5 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 5 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_5 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END ),0) satisfaction_num_4 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 4 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_4 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END ),0) satisfaction_num_3 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 3 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_3 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END ),0) satisfaction_num_2 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 2 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_2 \n";		
		sql +="              , COALESCE(SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END ),0) satisfaction_num_1 \n";
		sql +="              , CASE WHEN SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END ) > 0 THEN \n";
		sql +="                          CAST(COALESCE((ROUND(SUM(CASE WHEN satisfaction_num = 1 THEN 1 ELSE 0 END )\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,2)) * 100 ,0) AS INTEGER)  \n";
		sql +="                ELSE 0 END satisfaction_percent_1 \n";		
		sql +="              , ROUND(COALESCE(SUM(satisfaction_num)\\:\\:numeric / COUNT(satisfaction_num)\\:\\:numeric,0),2) Average_Ponnt \n";
		sql +="        from satisfaction_detail sd, satisfaction sa, programapply pa, program p \n";
		sql +="        where sd.satisfaction_seq=sa.seq \n";
		sql +="        and sa.programapply_seq = pa.seq \n";
		sql +="        and pa.program_seq=p.seq \n";
		if( programSeq != null) {
			sql +="    and pa.program_seq = :programSeq \n";
		}
		sql +=" group by pa.program_seq,p.name, p.seq \n";
		sql +=" ) x  \n";
		sql +=" order by x.name, x.seq, x.no \n ";
		
		LOG.debug("findStatisticsDetailByProgramSeq sql :  " + sql);
				
	    Query nativeQuery = em.createNativeQuery(sql);
	    if( programSeq != null) {
	    	nativeQuery.setParameter("programSeq", programSeq);
	    }
	    List<Object[]> resultList = nativeQuery.getResultList();
	    
	    return resultList;

	}

	//프로그램별 학생 개별 평균 점수 리스트
	@Override
	public List<Object[]> findStatisticsStudentDetailByProgramSeq(Long programSeq, Long studentSeq){		
		String sql = " select x.name, x.seq, x.student_seq, x.studnet_id, x.studnet_name, x.submit_date  \n";
		sql +="             , x.satisfaction_count, x.satisfaction_sum, x.satisfaction_average \n";
		sql +="        from \n";
		sql +="        (select p.name, p.seq, s.seq student_seq, s.id studnet_id, s.name studnet_name, sa.submit_date  \n";
		sql +="              , COALESCE(COUNT(satisfaction_num),0) satisfaction_count \n";
		sql +="              , COALESCE(SUM(satisfaction_num),0)  satisfaction_sum \n";
		sql +="              , CASE WHEN COALESCE(COUNT(satisfaction_num),0) > 0 THEN  \n";
		sql +="                          ROUND(COALESCE(SUM(satisfaction_num),0)\\:\\:numeric/COALESCE(COUNT(satisfaction_num),0)\\:\\:numeric,2)   \n";
		sql +="                ELSE 0 END satisfaction_average \n";		
		sql +="        from satisfaction_detail sd, satisfaction sa, programapply pa, program p, student s  \n";
		sql +="        where sd.satisfaction_seq=sa.seq  \n";
		sql +="        and sa.programapply_seq = pa.seq  \n";
		//sql +="        and sa.submit_date is not null \n";
		sql +="        and pa.program_seq=p.seq  \n";
		sql +="        and pa.student_seq=s.seq  \n";
		if( programSeq != null) {
			sql +="    and pa.program_seq = :programSeq \n";
		}
		if( studentSeq != null) {
			sql +="    and pa.student_seq = :studentSeq \n";
		}
		sql +=" group by pa.program_seq,p.name, p.seq, s.seq, s.id, s.name, sa.submit_date) x  \n";
		sql +=" order by x.name, x.seq, x.studnet_name \n ";
		
		LOG.debug("findStatisticsStudentDetailByProgramSeq sql :  " + sql);
				
	    Query nativeQuery = em.createNativeQuery(sql);
	    if( programSeq != null) {
	    	nativeQuery.setParameter("programSeq", programSeq);
	    }
	    if( studentSeq != null) {
	    	nativeQuery.setParameter("studentSeq", studentSeq);
	    }
	    List<Object[]> resultList = nativeQuery.getResultList();
	    
	    return resultList;

	}
}
