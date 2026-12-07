package com.chonnam.clu.mails.controller;

import com.chonnam.clu.mails.model.Template;
import com.chonnam.clu.mails.repositories.TemplateRepository;
import com.chonnam.clu.mails.service.TemplateService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/mails/templates")
public class TemplateController {

	private static Logger LOG = LogManager.getLogger(TemplateController.class);

	@Autowired
	TemplateRepository templateRepository;

	@Autowired
	TemplateService templateService;

//	SendMail generalSend = null;
//	SendMail reportSend = null;

	// template exists check
	@PostMapping("/ids/exists")
	public ResponseEntity templateCheck(@RequestBody Template template_req) {
		ResponseEntity re = null;

		re = templateService.templateCheck(template_req);


		return re;
	}

	// mail template create
	@PostMapping
	public ResponseEntity templateCreate(@RequestBody Template template_req) {
		ResponseEntity re = null;

		re = templateService.templateCreate(template_req);

		return re;
	}

	// mail template read
	@GetMapping
	public ResponseEntity templateReadAll(@RequestParam(required = false) Map<String, String> pageMap, Pageable pageable) {
		ResponseEntity re = null;

		re = templateService.templateRetrieveAll(pageMap, pageable);

		return re;
	}

	@GetMapping("/{seq}")
	public ResponseEntity templateReadSeq(@PathVariable String seq) {
		ResponseEntity re = null;

		re = templateService.templateRetrieveSeq(seq);

		return re;
	}

	// mail template update
	@PutMapping("/{seq}")
	public ResponseEntity templatePut(@PathVariable String seq, @RequestBody Template template_req) {
		ResponseEntity re = null;

		re = templateService.templateUpdate(seq, template_req);

		return re;
	}

	// mail template delete
	@DeleteMapping("/{seq}")
	public ResponseEntity templateDelete(@PathVariable String seq) {
		ResponseEntity re = null;

		re = templateService.templateDelete(seq);

		return re;
	}
}
