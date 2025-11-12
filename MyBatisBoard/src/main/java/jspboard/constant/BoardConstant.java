package jspboard.constant;

public final class BoardConstant {
	
	// File Upload Directory
	public static final String FILE_UPLOAD_DIRECTORY
	= "C:\\pub2504\\eclipse_jee_workspace\\MyBatisBoard\\src\\main\\webapp\\images\\";
	
	// 썸네일파일 경로
	public static final String THUMBNAIL_SAVE_PATH 
	= "C:\\pub2504\\eclipse_jee_workspace\\MyBatisBoard\\src\\main\\webapp\\images\\thumbs\\";
	
	// latest
	public static final int LATEST_ARTICLE_LIMIT = 5;
	public static final int LATEST_MEMBER_LIMIT = 5;
	public static final int LATEST_PHOTO_LIMIT = 10;
	
	// Page
	public static final int ARTICLE_COUNT_PER_PAGE = 10;
	public static final int PAGE_NUM_PER_BLOCK = 10;
	
	// Reply
	public static final String REPLY_SELECTLIST_QUERY
	= " select * from reply where rdelyn='N' and aid=? order by rid desc ";
	
	public static final String REPLY_INSERT_QUERY
	= " insert into reply values(seq_reply.nextval, ?, systimestamp, 'N', ?, ?) ";
	
	public static final String REPLY_DELETE_QUERY
	= " update reply set rdelyn='Y' where rid=? ";
	
} // class







































