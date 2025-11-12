package jspboard.command;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jspboard.dto.Photo;
import jspboard.service.ArticleService;
import jspboard.service.BoardService;
import jspboard.service.MemberService;
import jspboard.service.impl.ArticleServiceImpl;
import jspboard.service.impl.BoardServiceImpl;
import jspboard.service.impl.MemberServiceImpl;

public class MainCommand implements BoardCommand {
	
	private BoardService boardService;
	private ArticleService articleService;
	private MemberService memberService;
	
	public MainCommand() {
		this.boardService = new BoardServiceImpl();
		this.articleService = new ArticleServiceImpl();
		this.memberService = new MemberServiceImpl();
	}
	
	public String process(HttpServletRequest req, HttpServletResponse res)
		throws Exception {
		
		req.setAttribute("boardList", boardService.listBoard());
		req.setAttribute("latestArticleList", articleService.listArticle("121", "", 1, true));
		req.setAttribute("latestMemberList", memberService.listMember(true));
		req.setAttribute("latestPhotoList", articleService.getLatestPhotoList());
		
		return "/main.jsp";
		
	}
	
}









