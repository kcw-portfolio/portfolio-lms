package com.chonnam.clu;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SessionListener implements HttpSessionListener {

	private Logger LOG = LogManager.getLogger(SessionListener.class);
    
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        se.getSession().setMaxInactiveInterval(60*60*12); //세션만료(60초)*(60분)(*12식간)    	
    }
    
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {

    }
}

