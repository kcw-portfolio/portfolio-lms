package com.chonnam.clu.program.controllers;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.SystemDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.System;
import com.chonnam.clu.program.services.SystemService;
import com.chonnam.clu.utils.NetWorkUtils;

@RestController
@RequestMapping("/api/systems")
public class SystemController {

	private final Logger LOG = LogManager.getLogger(SystemController.class);
	
	SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	@Autowired
	SystemService systemService;
	
	// 시스템 정보 개별 조회
	@GetMapping()
	public SystemDto getOneBySeq() {
		return systemService.getOneBySeq(1L);
	}
	
	// 시스템 정보 개별 조회
	@GetMapping("/{seq}")
	public SystemDto getOneBySeq(@PathVariable Long seq) {
		seq = 1L;		//1로 고정
		return systemService.getOneBySeq(seq);
	}
	
	// 시스템 현재 시간 정보 반환
	@GetMapping("/times/currentdatetime")
	public String getcurrentTime() {		
		String currentDateTime = LocalDateTime.now().atZone(ZoneId.of("Asia/Seoul")).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ")); // 2020-06-12T09:59:44.441+0900
		return currentDateTime;
	}
	
	// 시스템 정보  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public SystemDto insert(HttpServletRequest req, @RequestBody System system) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		system.setInsertedIp(clientIp);
		return systemService.insert(system);
	}

	// 시스템 정보  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public SystemDto update(HttpServletRequest req, @RequestBody System system) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		system.setUpdatedIp(clientIp);
		return systemService.update(system);
	}
	

	// 시스템 정보  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		systemService.delete(seqList);
	}	
}
