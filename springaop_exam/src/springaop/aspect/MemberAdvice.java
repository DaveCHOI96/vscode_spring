package springaop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class MemberAdvice {
	
	@Pointcut("execution(* springaop.dao.impl.MemberDaoImpl.listMember(..))")
	public void listMemberCut() {
	}
	
	@Pointcut("execution(* springaop.dao.impl.MemberDaoImpl.getMember(..))")
	public void getMemberCut() {
	}
	
	@Pointcut("execution(* springaop.dao.impl.MemberDaoImpl.insertMember(..))")
	public void insertMemberCut() {
	}
	
	@Pointcut("execution(* springaop.dao.impl.MemberDaoImpl.updateMember(..))")
	public void updateMemberCut() {
	}
	
	@Pointcut("execution(* springaop.dao.impl.MemberDaoImpl.deleteMember(..))")
	public void deleteMemberCut() {
	}
	

}
