package com.chonnam.clu;

import java.lang.annotation.Annotation;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;

@Component
//public class AuthInterceptor implements HandlerInterceptor {
public class AuthInterceptor extends HandlerInterceptorAdapter {
	
	private final Logger LOG = LogManager.getLogger(AuthInterceptor.class);

	@Autowired
	ServiceModeProperties serviceModeProperties;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		LOG.debug("request.getRequestURI() : " + request.getRequestURI());
		Auth auth = null;
		
		//특정 API Pass 처리
		// if(!"/api/users/login".equals(request.getRequestURI())) {
		IsAuth annotation = getAnnotation((HandlerMethod) handler, IsAuth.class);
		if (annotation != null) {

			if (!ObjectUtils.isEmpty(annotation)) {
				auth = annotation.isAuth();

				if (auth == Auth.AUTH) {					
					HttpSession session = request.getSession(false);
					if (session == null) {
						
						//return false;
						//throw new AuthenticationException("로그인이 필요합니다.");
						//throw new  ResponseEntity<>("로그인이 필요합니다.", HttpStatus.INTERNAL_SERVER_ERROR);
						//throw new  HttpRequestMethodNotSupportedException("POST");						
						request.setAttribute("exceptionClass", "AuthenticationException");
						request.setAttribute("code", 404);
						request.setAttribute("message", "로그인이 필요합니다.!!!");
			            request.getRequestDispatcher("/api/error").forward(request, response);
						
					}
					if (session != null) {
						Object obj = session.getAttribute("LOGIN");
						if (obj == null) {
							request.setAttribute("exceptionClass", "AuthenticationException");
							request.setAttribute("code", 404);
							request.setAttribute("message", "로그인이 필요합니다.!!!");
				            request.getRequestDispatcher("/api/error").forward(request, response);
						}
					}
				}
			}
		}
		// }
		return true;

	}

	private <A extends Annotation> A getAnnotation(HandlerMethod handlerMethod, Class<A> annotationType) {
		return Optional.ofNullable(handlerMethod.getMethodAnnotation(annotationType))
				.orElse(handlerMethod.getBeanType().getAnnotation(annotationType));
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {

	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {

	}

}