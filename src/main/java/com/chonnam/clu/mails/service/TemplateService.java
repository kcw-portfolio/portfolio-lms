package com.chonnam.clu.mails.service;

import com.chonnam.clu.mails.DTO.TemplateDTO;
import com.chonnam.clu.mails.VO.TemplateVO;
import com.chonnam.clu.mails.model.ReportList;
import com.chonnam.clu.mails.model.Template;
import com.chonnam.clu.mails.repositories.ReportListRepository;
import com.chonnam.clu.mails.repositories.TemplateRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.bohnman.squiggly.Squiggly;
import com.github.bohnman.squiggly.util.SquigglyUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TemplateService implements TemplateServiceInf{
    private static Logger LOG = LogManager.getLogger(TemplateService.class);

    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Autowired
    TemplateRepository templateRepository;

    @Autowired
    ReportListRepository reportListRepository;

    @Override
    public Template findBySeq(Long seq) {
        return templateRepository.findBySeq(seq);
    }

    public ResponseEntity templateCreate(Template template_req) {
        ResponseEntity re = null;
        ReportList RL = new ReportList();

        Date time = new Date();

        template_req.setInserted(Timestamp.valueOf(format.format(time)));
        template_req.setUpdated(Timestamp.valueOf(format.format(time)));

        ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Template.FILTER);
        mapper.setDateFormat(df);
        List<Map<String, Object>> responseAccount = SquigglyUtils.listify(mapper,templateRepository.save(template_req));

        re = ResponseEntity.ok(responseAccount);
        // template id에서 report 추출
        if(template_req.getType().equalsIgnoreCase("report")) {
            String name = template_req.getId();

            RL.setName(name);

            reportListRepository.save(RL);
        }

        return re;
    }

    @Override
    public Template findById(String id) {
        return templateRepository.getById(id);
    }

    public ResponseEntity templateCheck(Template template_req) {
        ResponseEntity re = null;

        if(template_req == null) {
            re = ResponseEntity.badRequest().build();
        } else {
            Template exists = findById(template_req.getId());

            Optional<Template> idCheck = Optional.ofNullable(exists);

            if (idCheck.isPresent())
                re = ResponseEntity.ok("can't create");
            else
                re = ResponseEntity.ok("can create");
        }

        return re;
    }

    public ResponseEntity templateRetrieveAll(Map<String, String> pageMap, Pageable pageable) {
        ResponseEntity re = null;

        if(pageMap.containsKey("page")){
            Page<Template> templatesPage = templateRepository.findAll(pageable);
            long total = templatesPage.getTotalElements();

            List<Template> mailTemplates = templatesPage.getContent();

            List<TemplateDTO> templateDTOS = mailTemplates.stream()
                    .map(m -> new TemplateDTO(m.getSeq(), m.getType(), m.getId(), m.getInserted(), m.getUpdated(), m.getDescript()))
                    .collect(Collectors.toList());

            templateDTOS.stream().forEach(LOG::info);

            TemplateVO vo = TemplateVO.builder().total(total).dataset(templateDTOS).build();
            re = ResponseEntity.ok(vo);
        }else{
            List<Template> mailTemplates = templateRepository.findAll();

            ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Template.FILTER);
            mapper.setDateFormat(df);
            List<Map<String, Object>> responseAccount = SquigglyUtils.listify(mapper,mailTemplates);

            re = ResponseEntity.ok(responseAccount);
        }

        return re;
    }

    public ResponseEntity templateRetrieveSeq(String seq) {
        ResponseEntity re = null;
        Template templateinfo = null;

        if(seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if(templateRepository.existsById(Long.parseLong(array[i]))) {
                    templateinfo = templateRepository.findBySeq(Long.parseLong(array[i]));
                    re = ResponseEntity.ok(templateinfo);
                }
//                else
//                    result = false;
            }
        } else {
            if(templateRepository.existsById(Long.parseLong(seq))) {
                templateinfo = templateRepository.findBySeq(Long.parseLong(seq));
                re = ResponseEntity.ok(templateinfo);
            }
//            else
//                result = false;
        }

        return re;
    }

    public ResponseEntity templateUpdate(String seq, Template template_req) {
        ResponseEntity re = null;

        Date time = new Date();

        Template template_Byseq = templateRepository.findBySeq(Long.parseLong(seq));

        template_Byseq.setUpdated(Timestamp.valueOf(format.format(time)));

        Optional.of(template_req)
                .map(Template::getId)
                .ifPresent(template_Byseq::setId);
        Optional.of(template_req)
                .map(Template::getType)
                .ifPresent(template_Byseq::setType);
        Optional.of(template_req)
                .map(Template::getSubject)
                .ifPresent(template_Byseq::setSubject);
        Optional.of(template_req)
                .map(Template::getBody)
                .ifPresent(template_Byseq::setBody);
        Optional.of(template_req)
                .map(Template::getDescript)
                .ifPresent(template_Byseq::setDescript);

        re = ResponseEntity.ok(templateRepository.save(template_Byseq));

        return re;
    }

    public ResponseEntity templateDelete(String seq) {
        ResponseEntity re = null;

        if(seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if(templateRepository.existsById(Long.parseLong(array[i]))) {
                    boolean a;

                    Template template = templateRepository.findBySeq(Long.parseLong(array[i]));
                    ReportList repo = reportListRepository.findByName(template.getId());

                    a = Optional.ofNullable(repo)
                            .map(ReportList::getName)
                            .isPresent();

                    if (a) {
                        reportListRepository.deleteById(repo.getSeq());;
                    }
                    templateRepository.deleteById(Long.parseLong(array[i]));

                    re = ResponseEntity.ok().build();
                }
//                else
//                    result = false;
            }
        } else {
            if(templateRepository.existsById(Long.parseLong(seq))) {
                boolean a;

                Template template = templateRepository.findBySeq(Long.parseLong(seq));
                ReportList repo = reportListRepository.findByName(template.getId());

                a = Optional.ofNullable(repo)
                        .map(ReportList::getName)
                        .isPresent();

                if (a) {
                    reportListRepository.deleteById(repo.getSeq());
                }
                templateRepository.deleteById(Long.parseLong(seq));

                re = ResponseEntity.ok().build();
            }
//            else
//                result = false;
        }

        return re;
    }
}
