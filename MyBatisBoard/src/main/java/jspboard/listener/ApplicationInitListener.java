package jspboard.listener;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import jspboard.constant.BoardConstant;

public class ApplicationInitListener implements ServletContextListener {
	
    @Override
    public void contextInitialized(ServletContextEvent sce) {
    	
    	ServletContext sc = sce.getServletContext();
    	sc.setAttribute(
            "LATEST_ARTICLE_LIMIT",
            BoardConstant.LATEST_ARTICLE_LIMIT
        );
    	sc.setAttribute(
    			"LATEST_MEMBER_LIMIT",
    			BoardConstant.LATEST_MEMBER_LIMIT
    			);
    }
    
}
