<%@page import="jspboard.model.Board"%>
<%@page import="jspboard.service.impl.BoardServiceImpl"%>
<%@page import="jspboard.service.BoardService"%>
<%@page import="java.util.List"%>
<%@page import="jspboard.model.Member"%>
<%@page import="jspboard.service.impl.MemberServiceImpl"%>
<%@page import="jspboard.service.MemberService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%

	BoardService boardService = new BoardServiceImpl();

	// registBoard
	/*
	int result = boardService.registBoard(
		new Board(0, "자유게시판", null, null)
	);
	out.println(result>0 ? "등록 성공!" : "등록 실패!");
	*/

	// dummy data insert
	/*
	for (int i=1; i<=100; i++) {
		boardService.registBoard(
				new Board(0, "board"+i, null, null)
			);
	}
	*/
	
	// listBoard
	/*
	List<Board> boardList = boardService.listBoard();
	out.print(boardList);
	*/
	
	// getBoard
	/*
	Board board = boardService.getBoard(2);
	out.print(board);
	*/
	
	// modifyBoard
	/*
	int result = boardService.modifyBoard(
		new Board(2, "수정board", null, "Y")
	);
	out.println(result>0 ? "수정 성공!" : "수정 실패!");
	*/
	
	// removeMember
	/*
	int result = boardService.removeBoard(2);
		out.println(result>0 ? "삭제 성공!" : "삭제 실패!");
	*/
	
%>














