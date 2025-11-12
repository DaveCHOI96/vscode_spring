package jspboard.dao;

import java.util.List;

import jspboard.dto.Photo;
import jspboard.model.Article;

public interface ArticleDao {
	
	public default List<Article> selectArticle(String bid, String searchWord, int currPageNum, boolean isLatest) 
		throws Exception {
		return null;
	};
	
	public default Article selectArticle(int aid) throws Exception {
		return null;
	};
	
	public default int insertArticle(Article article) throws Exception{
		return 0;
	};
	
	public default int updateArticle(Article article) throws Exception {
		return 0;
	};
	
	public default int deleteArticle(int aid) throws Exception {
		return 0;
	};
	
	public default int getNextAid() throws Exception {
		return 0;
	}	
	
	public default int getTotalArticleCount(String bid, String searchWord) throws Exception {
		return 0;
	}
	
	public default List<Photo> getLatestPhotoList() throws Exception {
		return null;
	}	

}