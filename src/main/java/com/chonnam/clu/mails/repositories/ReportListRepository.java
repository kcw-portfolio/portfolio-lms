package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.ReportList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportListRepository extends JpaRepository<ReportList, Long> {
	List<ReportList> findBySeq(Long seq);
	//ReportList findBySeq(Long seq);
	ReportList findByName(String name);	// retrieve
	ReportList deleteByName(String name);
}
