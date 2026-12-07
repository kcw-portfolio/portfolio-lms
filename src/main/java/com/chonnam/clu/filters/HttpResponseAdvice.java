package com.chonnam.clu.filters;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HttpResponseAdvice{

	private final Logger LOG = LogManager.getLogger(HttpResponseAdvice.class);

	@ExceptionHandler(Exception.class)
	public Map handlerException(Exception e, HttpServletRequest request) {
		Integer code = (Integer) request.getAttribute("code");
		e.printStackTrace();
		Map result = new HashMap();
		result.put("code", code);
		result.put("message", e.getMessage());

		return result;
	}
}