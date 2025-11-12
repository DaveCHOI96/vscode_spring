package jspboard.dao.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.ibatis.session.SqlSession;

import jspboard.constant.BoardConstant;
import jspboard.dao.ArticleDao;
import jspboard.dto.ArticleSelectParam;
import jspboard.dto.Photo;
import jspboard.model.Article;
import jspboard.util.SqlSessionUtil;

public class ArticleDaoImpl implements ArticleDao {
	
	@Override
	public List<Article> selectArticle(String bid, String searchWord, 
		int currPageNum, boolean isLatest) throws Exception {

		int startRownum 
			= (currPageNum-1) * BoardConstant.ARTICLE_COUNT_PER_PAGE + 1;
		int endRownum = currPageNum *  BoardConstant.ARTICLE_COUNT_PER_PAGE;
		
		ArticleSelectParam param = new ArticleSelectParam(
				bid, searchWord, isLatest, startRownum, endRownum, BoardConstant.LATEST_ARTICLE_LIMIT
			);		
		
		SqlSession session = SqlSessionUtil.getSqlSession();
		List<Article> articleList 
			= session.selectList("jspboard.mapper.selectArticle", param);
		SqlSessionUtil.closeSqlSession(session);
		return articleList;
		
	}
	
	@Override
	public Article selectArticle(int aid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		Article article = session.selectOne("jspboard.mapper.selectArticleByAid", aid);
		SqlSessionUtil.closeSqlSession(session);
		return article;
	}
	
	@Override
	public int insertArticle(Article article) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.insertArticle", article);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int updateArticle(Article article) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.updateArticle", article);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int deleteArticle(int aid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.deleteArticle", aid);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int getNextAid() throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int aid = session.selectOne("jspboard.mapper.getNextAid");
		SqlSessionUtil.closeSqlSession(session);
		return aid;
	}
	
	@Override
	public int getTotalArticleCount(String bid, String searchWord) throws Exception {
		
		String whereQuery = "";
		if (bid!=null && !bid.equals("")) whereQuery += " and bid=" + bid + " "; 
		if (searchWord!=null && !searchWord.equals("")) {
			whereQuery += " and (atitle like '%" + searchWord 
					+ "%' or acontent like '%" + searchWord + "%') ";
		}		
		
		SqlSession session = SqlSessionUtil.getSqlSession();
		int count = session.selectOne("jspboard.mapper.getTotalArticleCount", whereQuery);
		SqlSessionUtil.closeSqlSession(session);
		
		return count;
		
	}
	
	@Override
	public List<Photo> getLatestPhotoList() throws Exception {

		SqlSession session = SqlSessionUtil.getSqlSession();
		List<Photo> photoList = session.selectList("jspboard.mapper.getLatestPhotoList",
			BoardConstant.LATEST_PHOTO_LIMIT);
		SqlSessionUtil.closeSqlSession(session);		
		
		List<Photo> latestPhotoList = null;
		if (photoList!=null) {
			Iterator<Photo> it = photoList.iterator();
			latestPhotoList = new ArrayList<Photo>();
			while (it.hasNext()) {
				Photo photo = (Photo)it.next();
				photo.setLinkUrl("\\article\\getArticle.do?bid="+photo.getBid()
					+"&aid="+photo.getAid());
				photo.setImgUrl("\\images\\thumbs" + photo.getAfsfname()
					.substring(photo.getAfsfname().lastIndexOf("\\images")+7));
				latestPhotoList.add(photo);
			}
		}
		return latestPhotoList;
		
	}

} // class











