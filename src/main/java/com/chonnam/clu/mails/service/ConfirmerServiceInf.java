package com.chonnam.clu.mails.service;

import com.chonnam.clu.mails.model.Confirmer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ConfirmerServiceInf {
    Page<Confirmer> findAll(Pageable pageable);
    Confirmer findBySeq(Long seq);
    Confirmer findByEmail(String email);
//    Confirmer findByConfirmer(Confirmer confirmer);
}
