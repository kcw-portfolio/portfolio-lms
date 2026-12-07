package com.chonnam.clu.mails.service;


import com.chonnam.clu.mails.model.Template;

public interface TemplateServiceInf {
    Template findBySeq(Long seq);
    Template findById(String id);
}
