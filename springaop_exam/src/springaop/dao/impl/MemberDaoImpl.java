package springaop.dao.impl;

import java.util.List;

import springaop.dao.MemberDao;
import springaop.model.Member;

public class MemberDaoImpl implements MemberDao {
	
	@Override
	public List<Member> listMember() {
		return MemberDao.super.listMember();
	}
	
	@Override
	public Member getMember(String mid) {
		return MemberDao.super.getMember(mid);
	}
	
	@Override
	public int insertMember(Member member) {
		return MemberDao.super.insertMember(member);
	}
	
	@Override
	public int updatetMember(Member member) {
		return MemberDao.super.updatetMember(member);
	}
	
	@Override
	public int deleteMember(String mid) {
		return MemberDao.super.deleteMember(mid);
	}

}
