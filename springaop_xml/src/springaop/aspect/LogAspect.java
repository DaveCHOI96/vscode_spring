package springaop.aspect;


import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAspect {
	
	//모든 접근지정자, 모든 반환타입, springaop.service를 포함한 모든 하위 패키지, Impl로 끝나는 모든 클래스, 모든 메서드, 모든 파라미터
	@Pointcut("execution(* springaop.service..*Impl.*(..))")
	public void pointcut1() {
		
	}
	
	@After("pointcut1()")
	public void printMethodName() {
		System.out.println("@After printMethodName 호출됨!");
	}

}
