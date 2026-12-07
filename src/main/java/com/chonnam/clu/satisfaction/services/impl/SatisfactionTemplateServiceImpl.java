package com.chonnam.clu.satisfaction.services.impl;

import com.chonnam.clu.satisfaction.models.SatisfactionTemplate;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplateDetail;
import com.chonnam.clu.satisfaction.repositories.SatisfactionTemplateDetailRepository;
import com.chonnam.clu.satisfaction.repositories.SatisfactionTemplateRepository;
import com.chonnam.clu.satisfaction.services.SatisfactionTemplateService;
import com.chonnam.clu.utils.UpdateUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class SatisfactionTemplateServiceImpl implements SatisfactionTemplateService {

    private final Logger LOG = LogManager.getLogger(SatisfactionTemplateServiceImpl.class);
    UpdateUtil updateUtil = new UpdateUtil();

    @Autowired
    SatisfactionTemplateRepository satisfactionTemplateRepository;
    @Autowired
    SatisfactionTemplateDetailRepository satisfactionTemplateDetailRepository;

    @Override
    public <T> T findAll(Map<String, String> parameters) {
        return (T) satisfactionTemplateRepository.findAllWithSearchParam(parameters, SatisfactionTemplate.class);
    }

    @Transactional
    @Override
    public SatisfactionTemplate save(SatisfactionTemplate satisfactionTemplate) {
        SatisfactionTemplate findSatisfactionTemplate = null;
        List<SatisfactionTemplateDetail> temp = satisfactionTemplate.getSatisfactionTemplateDetails();
        if (satisfactionTemplate.getSeq() != null && satisfactionTemplate.getSeq() > -1) {
            findSatisfactionTemplate = satisfactionTemplateRepository.findBySeq(satisfactionTemplate.getSeq());
            satisfactionTemplate.setSatisfactionTemplateDetails(null);
            updateUtil.copyNonNullProperties(satisfactionTemplate, findSatisfactionTemplate);
        } else {
            findSatisfactionTemplate = satisfactionTemplate;
            findSatisfactionTemplate.setSatisfactionTemplateDetails(null);
        }
        SatisfactionTemplate dd = satisfactionTemplateRepository.save(findSatisfactionTemplate);
        Long seq = dd.getSeq();
        satisfactionTemplateDetailRepository.saveAll(getSaveSatisfactionTemplateDetails(temp, seq));
        return satisfactionTemplateRepository.findBySeq(seq);
    }

    @Override
    public SatisfactionTemplate findOneBySeq(Long seq) {
        return satisfactionTemplateRepository.findBySeq(seq);
    }

    @Override
    public void delete(Long seq) {
        satisfactionTemplateRepository.deleteById(seq);
    }

    private List<SatisfactionTemplateDetail> getSaveSatisfactionTemplateDetails(List<SatisfactionTemplateDetail> satisfactionTemplateDetails
    , Long satisfactionTemplateSeq) {
        List<SatisfactionTemplateDetail> findSatisfactionTemplateDetails = new ArrayList<SatisfactionTemplateDetail>();
        List<Long> existedSeq = new ArrayList<>();
        for (int i = 0; i < satisfactionTemplateDetails.size(); i++) {
            SatisfactionTemplateDetail findSatisfactionTemplateDetail = null;
            if (satisfactionTemplateDetails.get(i).getSeq() != null
                    && satisfactionTemplateDetails.get(i).getSeq() > -1) {
                findSatisfactionTemplateDetail = satisfactionTemplateDetailRepository.findById(satisfactionTemplateDetails.get(i).getSeq()).get();
                updateUtil.copyNonNullProperties(satisfactionTemplateDetails.get(i), findSatisfactionTemplateDetail);
                existedSeq.add(satisfactionTemplateDetails.get(i).getSeq());
            } else {
                findSatisfactionTemplateDetail = satisfactionTemplateDetails.get(i);
            }
            findSatisfactionTemplateDetail.setSatisfactionTemplate(new SatisfactionTemplate(satisfactionTemplateSeq));
            findSatisfactionTemplateDetails.add(findSatisfactionTemplateDetail);
        }
        delNotExistedDetails(existedSeq, satisfactionTemplateSeq);
        return findSatisfactionTemplateDetails;
    }

    private void delNotExistedDetails(List<Long> existedSeq, Long templateSeq) {
        try {
            Specification<SatisfactionTemplateDetail> spec = (root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(root.get("satisfactionTemplate").get("seq"), templateSeq);
            List<SatisfactionTemplateDetail> satisfactionTemplateDetails = satisfactionTemplateDetailRepository.findAll(spec);
            boolean remove = false;
            for (int i = 0; i < satisfactionTemplateDetails.size(); i++) {
                remove = true;
                for (int j = 0; j < existedSeq.size(); j++) {
                    if (existedSeq.get(j).equals(satisfactionTemplateDetails.get(i).getSeq())) {
                        existedSeq.remove(j);
                        remove = false;
                        break;
                    }
                }
                if (remove) {
                    satisfactionTemplateDetailRepository.deleteById(satisfactionTemplateDetails.get(i).getSeq());
                }
            }
        } catch (Exception e) {
            LOG.info(e.getMessage());
        }
    }
}
