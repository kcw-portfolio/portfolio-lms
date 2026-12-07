package com.chonnam.clu.mails.service;


import com.chonnam.clu.mails.model.Account;

public interface AccountServiceInf {

    Account findBySeq(Long seq);
    Account findTop1ByLimitGreaterThan(int ttl);
    Account findById(String id);
}
