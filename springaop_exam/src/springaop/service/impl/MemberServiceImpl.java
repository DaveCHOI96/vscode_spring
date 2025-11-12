package springaop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springaop.dao.MemberDao;
import springaop.model.Member;
import springaop.service.MemberService;

@Service("memberService")
public class MemberServiceImpl implements MemberService {
	
	@Autowired
	private MemberDao memberDao;
	
	@Override
	public List<Member> listMember() {
		return memberDao.listMember();
	}
	
	@Override
	public Member getMember(String mid) {
		return memberDao.getMember(mid);
	}
	
	@Override
	public int insertMember(Member member) {
		return memberDao.insertMember(member);
	}
	
	@Override
	public int updatetMember(Member member) {
		return memberDao.updatetMember(member);
	}
	
	@Override
	public int deleteMember(String mid) {
		return memberDao.deleteMember(mid);
	}
}
