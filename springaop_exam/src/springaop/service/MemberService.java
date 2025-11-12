package springaop.service;

import java.util.List;

import springaop.model.Member;

public interface MemberService {
	
	public default List<Member> listMember() {return null;} 
	
	public default Member getMember(String mid) {return null;} 
	
	public default int insertMember(Member member) {return 0;} 
	
	public default int updatetMember(Member member) {return 0;} 
	
	public default int deleteMember(String mid) {return 0;} 

}
