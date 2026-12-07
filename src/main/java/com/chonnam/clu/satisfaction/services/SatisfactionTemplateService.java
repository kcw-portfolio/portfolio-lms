package com.chonnam.clu.satisfaction.services;

import com.chonnam.clu.satisfaction.models.SatisfactionTemplate;
import com.chonnam.clu.utils.SearchParam;

import java.util.List;
import java.util.Map;

public interface SatisfactionTemplateService {
    <T> T findAll(Map<String, String> parameters);
    SatisfactionTemplate save(SatisfactionTemplate satisfactionTemplate);
    SatisfactionTemplate findOneBySeq(Long seq);
    void delete(Long seq);
}
