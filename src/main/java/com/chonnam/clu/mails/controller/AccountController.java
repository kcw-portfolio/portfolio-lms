package com.chonnam.clu.mails.controller;

import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.mails.service.AccountSerivce;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/mails/accounts")
public class AccountController {

	private static Logger LOG = LogManager.getLogger(AccountController.class);

	@Autowired
	AccountRepository accountRepository;

	@Autowired
	AccountSerivce accountService;

	// account exists check
	@PostMapping("/ids/exists")
	public ResponseEntity accountCheck(@RequestBody Account account_req) {
		ResponseEntity re = null;

		re = accountService.accountCheck(account_req);

		return re;
	}

	// account create
	@PostMapping
	public ResponseEntity accountCreate(@RequestBody Account account_req) {
		ResponseEntity re = null;

		re = accountService.accountCreate(account_req);
		LOG.info("re : " + re.getStatusCode());
		return re;
	}

	// retrieve account info thru seq
	@GetMapping
	public ResponseEntity accountReadAll(@RequestParam(required = false) Map<String, String> pageMap, Pageable pageable) {
		ResponseEntity re = null;

		re = accountService.accountRetrieveAll(pageMap, pageable);
		LOG.info("re : " + re.getStatusCode());
		return re;
	}

	// retrieve account info thru seq
	@GetMapping("/{seq}")
	public ResponseEntity accountReadSeq(@PathVariable String seq) {
		ResponseEntity re = null;

		re = accountService.accountRetrieveSeq(seq);
		LOG.info("re : " + re.getStatusCode());
		return re;
	}

	// update account info thru seq
	@PutMapping("/{seq}")
	public ResponseEntity accountUpdate(@PathVariable String seq, @RequestBody Account account_req) {
		ResponseEntity re = null;

		re = accountService.accountUpdate(seq, account_req);

		return re;
	}

	// delete account info thru seq
	@DeleteMapping("/{seq}")
	public ResponseEntity accountDelete(@PathVariable String seq) {
		ResponseEntity re = null;

		re = accountService.accountDelete(seq);

		return re;
	}
}