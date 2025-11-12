package springaop.aspect;


import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAspect {
	
	//모든 접근지정자, 모든 반환타입, springaop.service를 포함한 모든 하위 패키지, Impl로 끝나는 모든 클래스, 모든 메서드, 모든 파라미터
	@Pointcut("execution(* springaop.service.*Impl.*(..))")
	public void pointcut1() {	
	}
	
	@Pointcut("execution(* springaop.service.impl.*.listPerson(..))")
	public void listPoint() {
	}
	
	@Pointcut("execution(* springaop.service.impl.*.getPerson(..))")
	public void getPoint() {
	}
	
	@Pointcut("execution(* springaop.service.impl.*.updatePerson(..))")
	public void updatePoint() {
	}
	
	
	@After("pointcut1()")
	public void printMethodName() {
		System.out.println("@After printMethodName 호출됨!");
	}
	
	@Before("listPoint()")
	public void listPointCut() {
		System.out.println("@Before listPerson메소드 호출 전!");
	}
	
	@After("getPoint()")
	public void getPointCut() {
		System.out.println("@After getPerson메소드 호출 후!");
	}
	
	@Around

}
