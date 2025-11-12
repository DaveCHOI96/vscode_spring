package jspboard.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jspboard.service.BoardService;
import jspboard.service.impl.BoardServiceImpl;

public class RemoveBoardCommand implements BoardCommand {
	
	private BoardService boardService;
	
	public RemoveBoardCommand() {
		this.boardService = new BoardServiceImpl();
	}
	
	@Override
	public String process(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		int bid = Integer.parseInt(req.getParameter("bid")==null ? "" : req.getParameter("bid"));
		
		boardService.removeBoard(bid);
		
		res.sendRedirect("/board/listBoard.do");
		
		return "";
	}

}















