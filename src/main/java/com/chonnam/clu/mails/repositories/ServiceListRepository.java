package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.ServiceList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceListRepository extends JpaRepository<ServiceList, Long> {
	ServiceList findByCode(String code);	// retrieve
	ServiceList findByService(String service);
}
