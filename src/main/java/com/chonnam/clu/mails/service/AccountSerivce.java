package com.chonnam.clu.mails.service;

import com.chonnam.clu.mails.DTO.AccountDTO;
import com.chonnam.clu.mails.VO.AccountVO;
import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.ServiceList;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.mails.repositories.ServiceListRepository;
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
public class AccountSerivce implements AccountServiceInf{
    private static Logger LOG = LogManager.getLogger(AccountSerivce.class);

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    ServiceListRepository serviceListRepository;
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public Account findBySeq(Long seq) {
        return accountRepository.findBySeq(seq);
    }

    @Override
    public Account findTop1ByLimitGreaterThan(int ttl) {
        return accountRepository.findTop1ByLimitGreaterThan(ttl);
    }

    @Override
    public Account findById(String id) {
        return accountRepository.findById(id);
    }

    public ResponseEntity accountCheck(Account account_req) {
        ResponseEntity re = null;

        if(account_req == null) {
            re = ResponseEntity.badRequest().build();
        } else {
            Account exists = findById(account_req.getId());

            Optional<Account> idCheck = Optional.ofNullable(exists);

            if (idCheck.isPresent())
                re = ResponseEntity.ok("can't create");
            else
                re = ResponseEntity.ok("can create");
        }

        return re;
    }

    public ResponseEntity accountCreate(Account account_req) {
        Date time = new Date();
        ResponseEntity re = null;
        boolean b1, b2;

        try {
            b1 = Optional.of(account_req)
                        .map(Account::getId)
                        .isPresent();
            if (b1) {
                account_req.setInserted(Timestamp.valueOf(format.format(time)));
                account_req.setUpdated(Timestamp.valueOf(format.format(time)));

                if (account_req.getService().equals("gmail")) {
                    account_req.setLimit(100);
                    account_req.setUsage(0);
                    account_req.setPort(465);
                } else if (account_req.getService().equals("hotmail")) {
                    account_req.setLimit(20);
                    account_req.setUsage(0);
                    account_req.setPort(587);
                } else {
                    account_req.setLimit(99999);
                    account_req.setUsage(0);

                    b2 = Optional.of(account_req)
                                .map(Account::getPort)
                                .isPresent();

                    if (!b2)
                        return ResponseEntity.notFound().eTag("Please, Set the port!!!").build();
                }

                boolean b;

                b = Optional.of(account_req)
                        .map(Account::getServer)
                        .isPresent();

                if (!b) {
                    if (account_req.getService().equals("gmail")) {
                        account_req.setServer("smtp.gmail.com");
                    } else if (account_req.getService().equals("hotmail")) {
                        account_req.setServer("smtp-mail.outlook.com");
                    } else {
                        account_req.setServer("localhost");
                    }
                } else {
                    LOG.info("server name : " + account_req.getServer());
                    account_req.setServer(account_req.getServer());
                }
            } else
                return ResponseEntity.notFound().eTag("please, Insert ID!!!").build();
        } catch(Exception e) {
            e.printStackTrace();
            re = ResponseEntity.status(500).build();

            return re;
        }

        accountRepository.save(account_req);

        ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Account.FILTER);
        mapper.setDateFormat(df);
        List<Map<String, Object>> responseAccount = SquigglyUtils.listify(mapper,accountRepository.save(account_req));

        re = ResponseEntity.ok(responseAccount);

        return re;
    }

    public ResponseEntity accountRetrieveAll(Map<String, String> pageMap, Pageable pageable) {
        ResponseEntity re = null;

        if(pageMap.containsKey("page")) {
            Page<Account> accountPage = accountRepository.findAll(pageable);

            long total = accountPage.getTotalElements();

            List<Account> mailAccount = accountPage.getContent();

            List<AccountDTO> AccountDTOS = mailAccount.stream().
                    map(m -> new AccountDTO(m.getSeq(), m.getService(), m.getServer(), m.getId(), m.getLimit(), m.getUsage(), m.getInserted(), m.getUpdated()))
                    .collect(Collectors.toList());

            AccountDTOS.stream().forEach(LOG::info);

            AccountVO vo = AccountVO.builder().total(total).dataset(AccountDTOS).build();

            re = ResponseEntity.ok(vo);
        } else {
            List<Account> accountinfo = accountRepository.findAll();

            ObjectMapper mapper = Squiggly.init(new ObjectMapper(), Account.FILTER);
            mapper.setDateFormat(df);
            List<Map<String, Object>> responseAccount = SquigglyUtils.listify(mapper,accountinfo);

            re = ResponseEntity.ok(responseAccount);
        }

        return re;
    }

    public ResponseEntity accountRetrieveSeq(String seq) {
        ResponseEntity re = null;
        Account accountinfo = null;

        if(seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if(accountRepository.existsById(Long.parseLong(array[i]))) {
                    accountinfo = accountRepository.findBySeq(Long.parseLong(array[i]));
                    re = ResponseEntity.ok(accountinfo);
                }
//                } else {
//                    re = ResponseEntity.status()
//                }
            }
        } else {
            if(accountRepository.existsById(Long.parseLong(seq))) {
                accountinfo = accountRepository.findBySeq(Long.parseLong(seq));
                re = ResponseEntity.ok(accountinfo);
            }
//            else
//                result = false;
        }

        return re;
    }

    public ResponseEntity accountUpdate(String seq, Account account_req) {
        ResponseEntity re = null;

        Date time = new Date();

        ServiceList SL;

        Account account_Byseq = accountRepository.findBySeq(Long.parseLong(seq));

        account_Byseq.setUpdated(Timestamp.valueOf(format.format(time)));

        Optional.of(account_req)
                .map(Account::getId)
                .ifPresent(account_Byseq::setId);
        Optional.of(account_req)
                .map(Account::getService)
                .ifPresent(account_Byseq::setService);

        if(!account_req.getService().equalsIgnoreCase("gmail")) {
            SL = serviceListRepository.findByService(account_req.getService());

            boolean a, b;

            a = Optional.of(account_req)
                    .map(Account::getLimit)
                    .isPresent();

            if (!a) {
                if (account_req.getService().equals("gmail")) {
                    account_Byseq.setLimit(100);
                    account_Byseq.setUsage(0);
                } else if (account_req.getService().equals("hotmail")) {
                    account_Byseq.setLimit(20);
                    account_Byseq.setUsage(0);
                } else {
                    account_Byseq.setLimit(10);
                    account_Byseq.setUsage(0);
                }
            } else
                account_Byseq.setLimit(SL.getLimit());

            b = Optional.of(account_req)
                    .map(Account::getServer)
                    .isPresent();

            if(!b) {
                if (account_req.getService().equals("gmail")) {
                    account_Byseq.setServer("smtp.gmail.com");
                } else if (account_req.getService().equals("hotmail")) {
                    account_Byseq.setServer("smtp-mail.outlook.com");
                } else {
                    account_Byseq.setServer("smtp." + account_req.getService() + ".com");
                }
            } else{
                LOG.info("server name : " + SL.getServer());
                account_Byseq.setServer(SL.getServer());
            }
        }
        re = ResponseEntity.ok(accountRepository.save(account_Byseq));

        return re;
    }

    public ResponseEntity accountDelete(String seq) {
        ResponseEntity re = null;

        if(seq.contains(",")) {
            String[] array = seq.split(",");

            int al = array.length;

            for (int i = 0; i < al; i++) {
                if(accountRepository.existsById(Long.parseLong(array[i]))) {
                    accountRepository.deleteById(Long.parseLong(array[i]));
                    re = ResponseEntity.ok().build();
                }
//                } else {
//                    re = ResponseEntity.status()
//                }
            }
        } else {
            if(accountRepository.existsById(Long.parseLong(seq))) {
                accountRepository.deleteById(Long.parseLong(seq));
                re = ResponseEntity.ok().build();
            }
//            else
//                result = false;
        }

        return re;
    }
}
