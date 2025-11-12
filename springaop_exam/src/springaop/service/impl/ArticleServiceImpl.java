package springaop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springaop.dao.ArticleDao;
import springaop.model.Article;
import springaop.service.ArticleService;

@Service("articleService")
public class ArticleServiceImpl implements ArticleService {
	
	@Autowired
	private ArticleDao articleDao;
	
	@Override
	public List<Article> listArticle() {
		return articleDao.listArticle();
	}
	
	@Override
	public Article getArticle(int aid) {
		return articleDao.getArticle(aid);
	}
	
	@Override
	public int insertArticle(Article article) {
		return articleDao.insertArticle(article);
	}
	
	@Override
	public int updateArticle(Article article) {
		return articleDao.updateArticle(article);
	}
	
	@Override
	public int deleteArticle(int aid) {
		return articleDao.deleteArticle(aid);
	}

}
