package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.Confirmer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfirmerRepository extends JpaRepository<Confirmer, Long> {
	Page<Confirmer> findAll(Pageable pageable);
	Confirmer findBySeq(Long seq);	// retrieve
	Confirmer findByEmail(String email);
//	Confirmer findByConfirmer(Confirmer confirmer);
}
