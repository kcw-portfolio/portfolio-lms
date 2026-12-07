package com.chonnam.clu.filters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.tuckey.web.filters.urlrewrite.UrlRewriteFilter;
import org.tuckey.web.filters.urlrewrite.UrlRewriter;

public class CustomURLRewriter extends UrlRewriteFilter {
	private final Logger LOG = LogManager.getLogger(CustomURLRewriter.class);
private UrlRewriter urlRewriter;

@Autowired
Environment env;

//@Override
//public void loadUrlRewriter(FilterConfig filterConfig) throws ServletException {
//    try {
//    	LOG.info("loadURLRewriter 진입");
//        ClassPathResource classPathResource = new ClassPathResource("urlrewrite.xml");
//        InputStream inputStream = classPathResource.getInputStream();
//        Conf conf1 = new Conf(filterConfig.getServletContext(), inputStream, "urlrewrite.xml", "");
//        urlRewriter = new UrlRewriter(conf1);
//    } catch (Exception e) {
//        throw new ServletException(e);
//    }
//}
//
//@Override
//public UrlRewriter getUrlRewriter(ServletRequest request, ServletResponse response, FilterChain chain) {
//	
//	LOG.info("request_url : " + ((HttpServletRequest)request).getRequestURL());
//	LOG.info("getURLwriter 진입");
//    return urlRewriter;
//}
//
//@Override
//public void destroyUrlRewriter() {
//    if(urlRewriter != null)
//        urlRewriter.destroy();
//}

}
