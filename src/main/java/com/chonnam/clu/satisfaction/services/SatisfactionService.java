package com.chonnam.clu.satisfaction.services;

import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsDto;
import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsStudentDetail;
import com.chonnam.clu.satisfaction.models.Satisfaction;
import com.chonnam.clu.utils.SearchParam;

import java.util.List;
import java.util.Map;

public interface SatisfactionService {
    <T> T findAll(Map<String, String> parameters);
    Satisfaction save(Satisfaction satisfaction);
    Satisfaction findOneByProgramApplySeq(Long seq);
    List<Satisfaction> findListByStudentSeq(Long studentSeq);
    List<Satisfaction> findListByProgramSeq(Long programSeq);
    Satisfaction findListByProgramSeqAndStudentSeq(Long programSeq, Long studentSeq);
    <T> T findStatistics(SearchParam searchParam, Map<String, String> parameters);
    SatisfactionStatisticsDto findStatisticsByProgramSeq(Long programSeq);
    SatisfactionStatisticsStudentDetail findStatisticsByProgramSeqAndStudentSeq(Long programSeq, Long studentSeq);
}
