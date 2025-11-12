package jspboard.dao.impl;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import jspboard.constant.BoardConstant;
import jspboard.dao.MemberDao;
import jspboard.model.Member;
import jspboard.util.SqlSessionUtil;

public class MemberDaoImpl implements MemberDao {
	
	@Override
	public List<Member> selectMember(boolean isLatest) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		List<Member> memberList = session.selectList("jspboard.mapper.selectMember",
			BoardConstant.LATEST_MEMBER_LIMIT);
		SqlSessionUtil.closeSqlSession(session);
		return memberList;
	}
	
	@Override
	public Member selectMember(String mid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		Member member = session.selectOne("jspboard.mapper.selectMemberByMid", mid);
		SqlSessionUtil.closeSqlSession(session);
		return member;
	}
	
	@Override
	public int insertMember(Member member) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.insertMember", member);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int updateMember(Member member) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.update("jspboard.mapper.updateMember", member);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int deleteMember(String mid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.delete("jspboard.mapper.deleteMember", mid);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public Member loginMember(Member member) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		Member loginMember = session.selectOne("jspboard.mapper.selectLoginMember", member);
		SqlSessionUtil.closeSqlSession(session);
		return loginMember;
	}

}















