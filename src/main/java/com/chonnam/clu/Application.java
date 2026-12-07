package com.chonnam.clu;

import javax.servlet.http.HttpSessionListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.datatables.repository.DataTablesRepositoryFactoryBean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Component;

import com.chonnam.clu.filters.CustomURLRewriter;
import com.chonnam.clu.program.repositories.Impl.CustomRepositoryImpl;
import com.chonnam.clu.utils.FileUploadProperties;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties({ FileUploadProperties.class })
//@EnableJpaRepositories(repositoryFactoryBeanClass = DataTablesRepositoryFactoryBean.class)
@EnableJpaRepositories(repositoryFactoryBeanClass = DataTablesRepositoryFactoryBean.class, repositoryBaseClass = CustomRepositoryImpl.class)
public class Application {
	private static final Logger LOG = LogManager.getLogger(Application.class);

	public static void main(String[] args) {


		long heapSize = Runtime.getRuntime().totalMemory();

		LOG.info("Heap Size : " + heapSize);

		LOG.info("Heap Size(M) : " + heapSize / (1024 * 1024) + " MB");


		SpringApplication.run(Application.class, args);
	}

	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

	//세션 시간 연장을 위한 추가
	@Bean
	public HttpSessionListener httpSessionListener() {
		return new SessionListener();
	}
	/*
	@Bean
	public FilterRegistrationBean tuckeyRegistrationBean() {
		LOG.info("filter 진입");
		final FilterRegistrationBean registrationBean = new FilterRegistrationBean();
		registrationBean.setFilter(new CustomURLRewriter());
		return registrationBean;
	}
	*/

//	 @Bean
//	    public FilterRegistrationBean urlRewrite(){
//	    	LOG.info("filter 진입");
//	        UrlRewriteFilter rewriteFilter=new UrlRewriteFilter();
//	        FilterRegistrationBean registration = new FilterRegistrationBean(rewriteFilter);
//	        registration.setUrlPatterns(Arrays.asList("/*"));
//	        Map initParam=new HashMap();
//	        initParam.put("modRewriteConfText","RewriteRule ^\\/(?!assets|event|api|rest)[\\w-_/]+$");
//	        registration.setInitParameters(initParam);
//	        return  registration;
//	    }

//	RewriteRegexRule openlayersRewriteRule = new RewriteRegexRule("^\\/(?!assets|event|api|rest)[\\w-_/]+$","/");
//    RewriteHandler rewrite = new RewriteHandler();
//    rewrite.setRewriteRequestURI(true);
//    rewrite.setRewritePathInfo(false);
//    rewrite.setOriginalPathAttribute("requestedPath");
//    rewrite.addRule(openlayersRewriteRule);
//    rewrite.setHandler(root);
//    server.setHandler(rewrite);

//	@Bean
//	public WebMvcConfigurer webMvcConfigurer() {
//		return new WebMvcConfigurer() {
//			@Override
//			public void addCorsMappings(CorsRegistry registry) {
//				registry.addMapping("/**")
//						.allowedOrigins("*")
//						.allowedMethods(HttpMethod.POST.name(),HttpMethod.PUT.name(), 
//										HttpMethod.DELETE.name(), HttpMethod.GET.name())
//						.allowCredentials(false);
//
//			}
//		};
//	}

//	@Bean
//	public WebMvcConfigurer webMvcConfigurer() {
//		
//		return new WebMvcConfigurer() {
//			
//			@Override
//			public void addCorsMappings(CorsRegistry registry) {
//				registry.addMapping("/api/**")
//						.allowedOrigins("http://192.168.0.139:10120")
//						.allowedMethods(HttpMethod.POST.name(),HttpMethod.PUT.name(), HttpMethod.DELETE.name(), HttpMethod.GET.name(), HttpMethod.OPTIONS.name())
//						.allowedHeaders("X-Requested-With","Content-Type")
//						.allowCredentials(true);
//			}
//		};
//	}
	
	
	@Component
	public class ApplicationStartup implements ApplicationListener<ApplicationReadyEvent> {
		
		@Override
		public void onApplicationEvent(final ApplicationReadyEvent event) {
			// start program porcess....			
			return;
		}
	}	
}
