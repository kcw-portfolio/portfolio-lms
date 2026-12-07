package com.chonnam.clu.mails.service;

import com.chonnam.clu.mails.DTO.ConfirmerDTO;
import com.chonnam.clu.mails.VO.ConfirmerVO;
import com.chonnam.clu.mails.model.Confirmer;
import com.chonnam.clu.mails.model.ReportList;
import com.chonnam.clu.mails.repositories.ConfirmerRepository;
import com.chonnam.clu.mails.repositories.ReportListRepository;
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
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Objects.nonNull;

@Service
public class ConfirmerService implements ConfirmerServiceInf {

    private static Logger LOG = LogManager.getLogger(ConfirmerService.class);

    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Autowired
    ConfirmerRepository confirmerRepository;

    @Autowired
    ReportListRepository reportListRepository;

    @Override
    public Page<Confirmer> findAll(Pageable pageable) {
        return confirmerRepository.findAll(pageable);
    }

    @Override
    public Confirmer findBySeq(Long seq) {
        return confirmerRepository.findBySeq(seq);
    }

    @Override
    public Confirmer findByEmail(String email) {
        return confirmerRepository.findByEmail(email);
    }

//    @Override
//    public void findByConfirmer(Confirmer conf_req) {
//        String[] array = conf_req.getReports().split(",");
//
//        int al = array.length;
//
//        for (int i = 0; i < al; i++) {
//            if(reportListRepository.existsById(Long.parseLong(array[i]))) {
//                conf_req.setReportLists(reportListRepository.findBySeq(Long.parseLong(array[i])));
//            }
//        }
//
//        confirmerRepository.findByConfirmer(conf_req);
//    }

    public ResponseEntity confirmerCheck(Confirmer confirmer_req) {
        ResponseEntity re = null;

        if (confirmer_req == null) {
            re = ResponseEntity.badRequest().build();
        } else {
            Confirmer exists = findByEmail(confirmer_req.getEmail());

            Optional<Confirmer> idCheck = Optional.ofNullable(exists);

            if (idCheck.isPresent())
                re = ResponseEntity.ok("can't create");
            else
                re = ResponseEntity.ok("can create");

        }

        return re;
    }

    public ResponseEntity confirmerCreate(Confirmer confirmer_req) {
        Date time = new Date();
        ResponseEntity re = null;
        Confirmer confirmer;

        LOG.info("confirmer_req.getSeq() : " + confirmer_req.getReports());

        try {
            Optional.of(confirmer_req)
                    .map(Confirmer::getEmail);

            confirmer = findByEmail(confirmer_req.getEmail());

            if (nonNull(confirmer)) {
                re = ResponseEntity.ok("Email is already exists!!!");

                return re;
            }

            confirmer_req.setInserted(Timestamp.valueOf(format.format(time)));
            confirmer_req.setUpdated(Timestamp.valueOf(format.format(time)));

            // seq가 존재하지 않을 때 필터링 기능 필요
            confirmer = confirmerRepository.save(confirmer_req);

//            LOG.info("exists: " + confirmer.getSeq());
//            List<ReportList> reportLists = new ArrayList<>();
//            // rerpot가 :seq 로 올 때,
//            if (confirmer_req.getReports().contains(",")) {
//                String[] array = confirmer_req.getReports().split(",");
//
//                int al = array.length;
//
//                for (int i = 0; i < al; i++) {
//                    Long seq = Long.valueOf(array[i]);
//                    Optional<ReportList> maybeReport = reportListRepository.findById(seq);
//                    ReportList reportList = maybeReport.orElse(null);
//                    if (nonNull(reportList)) {
//                        reportList.setConfirmer(confirmer);
//                        reportList = reportListRepository.save(reportList);
//                        reportLists.add(reportList);
//                        LOG.info(reportList.getConfirmer().getSeq());
//                    }
//                }
//                confirmer.setReportLists(reportLists);
//                confirmer.setInserted(Timestamp.valueOf(format.format(time)));
//                confirmer.setUpdated(Timestamp.valueOf(format.format(time)));
//                confirmer = confirmerRepository.save(confirmer);
//            } else {
//                Long seq = Long.valueOf(confirmer_req.getReports());
//                Optional<ReportList> maybeReport = reportListRepository.findById(seq);
//                ReportList reportList = maybeReport.orElse(null);
//                if (nonNull(reportList)) {
//                    reportList.setConfirmer(confirmer);
//                    reportList = reportListRepository.save(reportList);
//                    reportLists.add(reportList);
//                    LOG.info(reportList.getConfirmer().getSeq());
//                }
//                confirmer.setReportLists(reportLists);
//                confirmer.setInserted(Timestamp.valueOf(format.format(time)));
//                confirmer.setUpdated(Timestamp.valueOf(format.format(time)));
//                confirmer = confirmerRepository.save(confirmer);
//            }

            ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Confirmer.FILTER);
            mapper.setDateFormat(df);
            List<Map<String, Object>> responseAccount = SquigglyUtils.listify(mapper, confirmer);

            re = ResponseEntity.ok(responseAccount);

            return re;
        } catch (Exception e) {
            e.printStackTrace();
            re = ResponseEntity.status(500).build();
        }

        return re;
    }

    public ResponseEntity confirmerRetrieveAll(Map<String, String> pageMap, Pageable pageable) {
        ResponseEntity re = null;

        if (pageMap.containsKey("page")) {
            Page<Confirmer> confirmerPage = confirmerRepository.findAll(pageable);

            long total = confirmerPage.getTotalElements();

            List<Confirmer> mailConfirmer = confirmerPage.getContent();

            List<ConfirmerDTO> ConfirmerDTOS = mailConfirmer.stream().
                    map(m -> new ConfirmerDTO(m.getSeq(), m.getEmail(), m.getReports(), m.getInserted(), m.getUpdated()))
                    .collect(Collectors.toList());

            ConfirmerDTOS.forEach(LOG::info);

            ConfirmerVO vo = ConfirmerVO.builder().total(total).dataset(ConfirmerDTOS).build();

            re = ResponseEntity.ok(vo);
        } else {
            List<Confirmer> confirminfo = confirmerRepository.findAll();

            ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Confirmer.FILTER);
            mapper.setDateFormat(df);
            List<Map<String, Object>> responseConfirm = SquigglyUtils.listify(mapper, confirminfo);

            re = ResponseEntity.ok(responseConfirm);
        }

        return re;
    }

    public ResponseEntity confirmerRetrieveSeq(String seq) {
        Date time = new Date();

        ResponseEntity re = null;
        Confirmer confirminfo = null;

        if (seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if (confirmerRepository.existsById(Long.parseLong(array[i]))) {
                    confirminfo = confirmerRepository.findBySeq(Long.parseLong(array[i]));
                    confirminfo = confirmerRepository.save(confirminfo);

                    List<ReportList> reportLists = new ArrayList<>();

                    if (confirminfo.getReports().contains(",")) {
                        String[] array2 = confirminfo.getReports().split(",");

                        int al2 = array2.length;

                        for (int j = 0; j < al2; j++) {
                            Long seq2 = Long.valueOf(array2[i]);
                            Optional<ReportList> maybeReport = reportListRepository.findById(seq2);
                            ReportList reportList = maybeReport.orElse(null);
                            if (nonNull(reportList)) {
                                reportList.setConfirmer(confirminfo);
                                reportList = reportListRepository.save(reportList);
                                reportLists.add(reportList);
                                LOG.info(reportList.getConfirmer().getSeq());
                            }
                        }
                        confirminfo.setReportLists(reportLists);
                        confirminfo.setInserted(Timestamp.valueOf(format.format(time)));
                        confirminfo.setUpdated(Timestamp.valueOf(format.format(time)));
                        confirminfo = confirmerRepository.save(confirminfo);
                    } else {
                        if (confirmerRepository.existsById(Long.parseLong(seq))) {
                            confirminfo = confirmerRepository.findBySeq(Long.parseLong(seq));

                            confirminfo = confirmerRepository.save(confirminfo);

                            Long seq3 = Long.valueOf(confirminfo.getReports());
                            Optional<ReportList> maybeReport = reportListRepository.findById(seq3);
                            ReportList reportList = maybeReport.orElse(null);
                            if (nonNull(reportList)) {
                                reportList.setConfirmer(confirminfo);
                                reportList = reportListRepository.save(reportList);
                                reportLists.add(reportList);
                                LOG.info(reportList.getConfirmer().getSeq());
                            }
                            confirminfo.setReportLists(reportLists);
                            confirminfo.setInserted(Timestamp.valueOf(format.format(time)));
                            confirminfo.setUpdated(Timestamp.valueOf(format.format(time)));
                            confirminfo = confirmerRepository.save(confirminfo);

                            re = ResponseEntity.ok(confirminfo);
                        }
                    }

                    re = ResponseEntity.ok(confirminfo);
                }
//                else
//                    result = false;
            }
        } else {
            if (confirmerRepository.existsById(Long.parseLong(seq))) {
                confirminfo = confirmerRepository.findBySeq(Long.parseLong(seq));

                String reports = confirminfo.getReports();

                if(reports.contains(",")) {
                    String[] splitReports = reports.split(",");

                    for(String i: splitReports) {
                        List<ReportList> RL = reportListRepository.findBySeq(Long.parseLong(i));
                        confirminfo.setReportLists(RL);
                    }
                }

                confirminfo = confirmerRepository.save(confirminfo);
//
//                List<ReportList> reportLists = new ArrayList<>();
//
//                if (confirminfo.getReports().contains(",")) {
//                    String[] array2 = confirminfo.getReports().split(",");
//
//                    int al2 = array2.length;
//
//                    for (int j = 0; j < al2; j++) {
//                        Long seq2 = Long.valueOf(array2[j]);
//                        Optional<ReportList> maybeReport = reportListRepository.findById(seq2);
//                        ReportList reportList = maybeReport.orElse(null);
//                        if (nonNull(reportList)) {
//                            reportList.setConfirmer(confirminfo);
//                            reportList = reportListRepository.save(reportList);
//                            reportLists.add(reportList);
//                            LOG.info(reportList.getConfirmer().getSeq());
//                        }
//                    }
//                    confirminfo.setReportLists(reportLists);
//                    confirminfo.setInserted(Timestamp.valueOf(format.format(time)));
//                    confirminfo.setUpdated(Timestamp.valueOf(format.format(time)));
//                    confirminfo = confirmerRepository.save(confirminfo);
//                } else {
//                    if (confirmerRepository.existsById(Long.parseLong(seq))) {
//                        confirminfo = confirmerRepository.findBySeq(Long.parseLong(seq));
//
//                        confirminfo = confirmerRepository.save(confirminfo);
//                        LOG.info("\n\nconfirminfo.getReports : " + confirminfo.getReports());
//                        String seq3 = confirminfo.getReports();
//                        Optional<ReportList> maybeReport = reportListRepository.findById(seq3);
//                        ReportList reportList = maybeReport.orElse(null);
//                        if (nonNull(reportList)) {
//                            reportList.setConfirmer(confirminfo);
//                            reportList = reportListRepository.save(reportList);
//                            reportLists.add(reportList);
//                            LOG.info(reportList.getConfirmer().getSeq());
//                        }
//                        confirminfo.setReportLists(reportLists);
//                        confirminfo.setInserted(Timestamp.valueOf(format.format(time)));
//                        confirminfo.setUpdated(Timestamp.valueOf(format.format(time)));
//                        confirminfo = confirmerRepository.save(confirminfo);
//
//                        re = ResponseEntity.ok(confirminfo);
//                    }
//                }

                re = ResponseEntity.ok(confirminfo);
            }
//            else
//                result = false;
        }

        return re;
    }

    public ResponseEntity confirmerUpdate(String seq, Confirmer confirmer_req) {
        ResponseEntity re = null;

        Confirmer confirmer;

        Date time = new Date();

        Confirmer confirmer_Byseq = confirmerRepository.findBySeq(Long.parseLong(seq));

        confirmer_Byseq.setUpdated(Timestamp.valueOf(format.format(time)));

        Optional.of(confirmer_req)
                .map(Confirmer::getEmail)
                .ifPresent(confirmer_Byseq::setEmail);

        confirmer = confirmerRepository.save(confirmer_Byseq);
//        List<ReportList> reportLists = new ArrayList<>();

//        if (confirmer_req.getReports().contains(",")) {
//            String[] array = confirmer_req.getReports().split(",");
//
//            int al = array.length;
//
//            for (int i = 0; i < al; i++) {
//                Long seq1 = Long.valueOf(array[i]);
//                Optional<ReportList> maybeReport = reportListRepository.findById(seq1);
//                ReportList reportList = maybeReport.orElse(null);
//                if (nonNull(reportList)) {
//                    reportList.setConfirmer(confirmer);
//                    reportList = reportListRepository.save(reportList);
//                    reportLists.add(reportList);
//                    LOG.info(reportList.getConfirmer().getSeq());
//                }
//            }
//            confirmer.setReportLists(reportLists);
//            confirmer.setInserted(Timestamp.valueOf(format.format(time)));
//            confirmer.setUpdated(Timestamp.valueOf(format.format(time)));
//            confirmer = confirmerRepository.save(confirmer);
//        } else {
//            Long seq1 = Long.valueOf(confirmer_req.getReports());
//            Optional<ReportList> maybeReport = reportListRepository.findById(seq1);
//            ReportList reportList = maybeReport.orElse(null);
//            if (nonNull(reportList)) {
//                reportList.setConfirmer(confirmer);
//                reportList = reportListRepository.save(reportList);
//                reportLists.add(reportList);
//                LOG.info(reportList.getConfirmer().getSeq());
//            }
//            confirmer.setReportLists(reportLists);
//            confirmer.setInserted(Timestamp.valueOf(format.format(time)));
//            confirmer.setUpdated(Timestamp.valueOf(format.format(time)));
//            confirmer = confirmerRepository.save(confirmer);
//        }

        re = ResponseEntity.ok(confirmerRepository.save(confirmer));

        return re;
    }

    public ResponseEntity confirmerDelete(String seq) {
        ResponseEntity re = null;

        if (seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if (confirmerRepository.existsById(Long.parseLong(array[i]))) {
                    confirmerRepository.deleteById(Long.parseLong(array[i]));
                    re = ResponseEntity.ok().build();
                }
//                else
//                    result = false;
            }
        } else {
            if (confirmerRepository.existsById(Long.parseLong(seq))) {
                confirmerRepository.deleteById(Long.parseLong(seq));
                re = ResponseEntity.ok().build();
            }
//            else
//                result = false;
        }

        return re;
    }
}
