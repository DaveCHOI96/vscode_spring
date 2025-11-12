package springaop.dao.impl;

import java.util.List;

import springaop.dao.ArticleDao;
import springaop.model.Article;

public class ArticleDaoImpl implements ArticleDao {
	
	@Override
	public List<Article> listArticle() {
		return ArticleDao.super.listArticle();
	}
	
	@Override
	public Article getArticle(int aid) {
		return ArticleDao.super.getArticle(aid);
	}
	
	@Override
	public int insertArticle(Article article) {
		return ArticleDao.super.insertArticle(article);
	}
	
	@Override
	public int updateArticle(Article article) {
		return ArticleDao.super.updateArticle(article);
	}
	
	@Override
	public int deleteArticle(int aid) {
		return ArticleDao.super.deleteArticle(aid);
	}

}
