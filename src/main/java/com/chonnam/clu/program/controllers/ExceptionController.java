package com.chonnam.clu.program.controllers;

import java.io.IOException;

import javax.security.sasl.AuthenticationException;
import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExceptionController {

	private final Logger LOG = LogManager.getLogger(ExceptionController.class);

	/**
	 * 에러가 전달받아 처리하는 메서드.
	 * 
	 * @param request
	 * @throws Exception
	 */
	@CrossOrigin
	@GetMapping("/api/error")
	@ResponseBody
	public void apiError(HttpServletRequest request) throws Exception {
		String message = (String) request.getAttribute("message");
		String exception = (String) request.getAttribute("exceptionClass");
		if (exception.equals("UnauthorizedException")) {
			throw new RuntimeException(message);
		} else if (exception.equals("AuthenticationException")) {
			throw new AuthenticationException(message);
		} else if (exception.equals("CustomException")) {
			throw new IOException(message);

		} else {
			throw new Exception(message);
		}
	}

}
