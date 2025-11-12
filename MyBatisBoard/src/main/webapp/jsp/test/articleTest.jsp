<%@page import="jspboard.model.Article"%>
<%@page import="jspboard.service.impl.ArticleServiceImpl"%>
<%@page import="jspboard.service.ArticleService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
    ArticleService articleService = new ArticleServiceImpl();

        	for (int i=1; i<444; i++) {
        		Article article = new Article(
        		articleService.getNextAid(),
        		"신규게시물제목"+i,
        		"신규게시물내용신규게시물내용신규게시물내용신규게시물내용"+i,
        		null,
        		0,
        		0,
        		null,
        		"lee",
        		121,
        		"자유게시판"
        		);
        		articleService.registArticle(article);
        	}
    %>
