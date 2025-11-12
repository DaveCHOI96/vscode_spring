package jspboard.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jspboard.service.ArticleService;
import jspboard.service.impl.ArticleServiceImpl;

public class RemoveArticleCommand implements BoardCommand {
	
	private ArticleService articleService;
	
	public RemoveArticleCommand() {
		articleService = new ArticleServiceImpl();
	}
	
	@Override
	public String process(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		int aid = Integer.parseInt(req.getParameter("aid"));
		
		req.setAttribute("article", articleService.removeArticle(aid));
		
		return "/article/listArticle.do";
	}

}






