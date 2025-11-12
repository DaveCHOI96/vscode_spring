package jspboard.dao.impl;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import jspboard.dao.AfileDao;
import jspboard.model.Afile;
import jspboard.util.SqlSessionUtil;

public class AfileDaoImpl implements AfileDao {
	
	@Override
	public List<Afile> selectAfile(int aid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		List<Afile> afileList = session.selectList("jspboard.mapper.selectAfile", aid);
		SqlSessionUtil.closeSqlSession(session);
		return afileList;	
	}
	
	@Override
	public Afile getAfile(int afid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		Afile afile = session.selectOne("jspboard.mapper.getAfile", afid);
		SqlSessionUtil.closeSqlSession(session);
		return afile;		
	}
	
	@Override
	public int insertAfile(Afile afile) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.insertAfile", afile);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;
	}
	
	@Override
	public int updateAfile(Afile afile) throws Exception {
		return AfileDao.super.updateAfile(afile);
	}
	
	@Override
	public int deleteAfile(int afid) throws Exception {
		SqlSession session = SqlSessionUtil.getSqlSession();
		int result = session.insert("jspboard.mapper.deleteAfile", afid);
		session.commit();
		SqlSessionUtil.closeSqlSession(session);
		return result;		
	}
	
}
