package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.TemplateTypeList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemplateTypeListRepository extends JpaRepository<TemplateTypeList, Long> {
	TemplateTypeList findByCode(String code);
}
