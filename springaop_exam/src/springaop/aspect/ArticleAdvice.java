package springaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ArticleAdvice {
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.*(..))")
	public void allArticleCut() {
	}
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.listArticle(..))")
	public void listArticleCut() {
	}
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.getArticle(..))")
	public void getArticleCut() {
	}
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.insertArticle(..))")
	public void insertArticleCut() {
	}
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.updateArticle(..))")
	public void updateArticleCut() {
	}
	
	@Pointcut("execution(* springaop.service.impl.ArticleServiceImpl.deleteArticle(..))")
	public void deleteArticleCut() {
	}
	
	@Before("allArticleCut()")
	public void allArticleBefore(JoinPoint jp) {
		String methodName = jp.getSignature().getName();
		System.out.printf("[%s] 호출됨!\n", methodName);
	}
	
	

}
