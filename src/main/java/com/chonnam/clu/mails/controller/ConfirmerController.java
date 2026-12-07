package com.chonnam.clu.mails.controller;

import com.chonnam.clu.mails.model.Confirmer;
import com.chonnam.clu.mails.service.ConfirmerService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/mails/confirmers")
public class ConfirmerController {

	private static Logger LOG = LogManager.getLogger(ConfirmerController.class);

	@Autowired
	ConfirmerService confirmerService;

	// confirmer check
	@PostMapping("/ids/exists")
	public ResponseEntity confirmerCheck(@RequestBody Confirmer confirmer_req) {
		ResponseEntity re = null;

		re = confirmerService.confirmerCheck(confirmer_req);

		return re;
	}

	// url info create
	@PostMapping
	public ResponseEntity confirmerCreate(@RequestBody Confirmer confirmer_req) {
		ResponseEntity re = null;

		re = confirmerService.confirmerCreate(confirmer_req);

		return re;
	}

	@GetMapping
	public ResponseEntity confirmerReadAll(@RequestParam(required = false) Map<String, String> pageMap, Pageable pageable) {
		ResponseEntity re = null;
		LOG.info("INININININIIN \n");
		re = confirmerService.confirmerRetrieveAll(pageMap, pageable);
		LOG.info("re : " + re.getStatusCode());
		return re;
	}

	@GetMapping("/{seq}")
	public ResponseEntity confirmerReadSeq(@PathVariable String seq) {
		ResponseEntity re = null;

		re = confirmerService.confirmerRetrieveSeq(seq);

		return re;
	}

	// update url info thru seq
	@PutMapping("/{seq}")
	public ResponseEntity confirmerPut(@PathVariable String seq, @RequestBody Confirmer confirmer_req) {
		ResponseEntity re = null;

		re = confirmerService.confirmerUpdate(seq, confirmer_req);

		return re;
	}

	// delete url info thru seq
	@DeleteMapping("/{seq}")
	public ResponseEntity confirmerDelete(@PathVariable String seq) {
		ResponseEntity re = null;

		re = confirmerService.confirmerDelete(seq);

		return re;
	}
}
