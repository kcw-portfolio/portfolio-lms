package com.chonnam.clu.filters;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.chonnam.clu.AuthInterceptor;
import com.chonnam.clu.utils.HTMLCharacterEscapes;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.navercorp.lucy.security.xss.servletfilter.XssEscapeServletFilter;

/**
 *
 * @author ljo
 *
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

	private final Logger LOG = LogManager.getLogger(WebConfig.class);

	/*
	 * //#Excel DownLoad
	 * 
	 * @Autowired private ExcelXlsView excelXlsView;
	 * 
	 * //#Excel DownLoad
	 * 
	 * @Autowired private ExcelXlsxView excelXlsxView;
	 * 
	 * //#Excel DownLoad
	 * 
	 * @Autowired private ExcelXlsxStreamingView excelXlsxStreamingView; //#Excel
	 * DownLoad
	 * 
	 * @Override public void configureViewResolvers(ViewResolverRegistry registry) {
	 * registry.enableContentNegotiation(excelXlsView, excelXlsxView,
	 * excelXlsxStreamingView); }
	 */

	// rewrite 사용안함
//	@Override
//	public void addViewControllers(ViewControllerRegistry registry) {
//		LOG.info("addViewControllers 진입");
//		registry.addViewController("/notFound").setViewName("/");
////		registry.addRedirectViewController("/notFound", "/");
////		registry.addViewController("/notFound").setViewName("/");
//	}
//  //rewrite 사용안함
//	@Bean
//	public WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> containerCustomizer() {
//		LOG.info("customizer 진입");
//		return container -> {
//			container.addErrorPages(new ErrorPage(HttpStatus.NOT_FOUND,
//	                "/notFound"));
//			LOG.info("customizer 진입2");
//		};
//	}

	@Bean
	public FilterRegistrationBean getFilterRegistrationBean() {
		FilterRegistrationBean registrationBean = new FilterRegistrationBean();
		registrationBean.setFilter(new CORSFilter());
		registrationBean.addUrlPatterns("/api");
		registrationBean.addUrlPatterns("/api/*");
//        registrationBean.setOrder(2);
		return registrationBean;
	}

//	@Bean
//    public FilterRegistrationBean getFilterRegistrationBean2(){
//        FilterRegistrationBean registrationBean = new FilterRegistrationBean();
//        registrationBean.setFilter(new XssEscapeServletFilter());
//        registrationBean.setOrder(1);
//        registrationBean.addUrlPatterns("/api");
//        registrationBean.addUrlPatterns("/api/*");    //filter를 거칠 url patterns
////        registrationBean.setOrder(1);
//        return registrationBean;
//    }

	@Bean
	public FilterRegistrationBean<XssEscapeServletFilter> filterRegistrationBean() {
		FilterRegistrationBean<XssEscapeServletFilter> filterRegistration = new FilterRegistrationBean<>();
		filterRegistration.setFilter(new XssEscapeServletFilter());
		filterRegistration.setOrder(1);
		filterRegistration.addUrlPatterns("/**");

		return filterRegistration;
	}

	@Override
	public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
		converters.add(escapingConverter());

	}

	@Bean
	public HttpMessageConverter escapingConverter() {
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.getFactory().setCharacterEscapes(new HTMLCharacterEscapes());

		MappingJackson2HttpMessageConverter escapingConverter = new MappingJackson2HttpMessageConverter();
		escapingConverter.setObjectMapper(objectMapper);

		return escapingConverter;
	}
	
	//로그인 세션 체크용
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		//registry.addInterceptor((HandlerInterceptor)new AuthInterceptor()).addPathPatterns("/api/**").excludePathPatterns("/**");
		registry.addInterceptor((HandlerInterceptor)new AuthInterceptor()).addPathPatterns("/api/**");
	}

}
