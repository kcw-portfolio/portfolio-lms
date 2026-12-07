package com.chonnam.clu.satisfaction.repositories.custom;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface SatisfactionRepositoryCustom {
	public List<Object[]> findStatisticsDetailByProgramSeq(Long programSeq);
	public List<Object[]> findStatisticsStudentDetailByProgramSeq(Long programSeq, Long studentSeq);
}
