package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

	Account findBySeq(Long seq);	// retrieve
	Account findTop1ByLimitGreaterThan(int ttl);
	Account findById(String id);
}
