package springaop.model;

import java.io.Serializable;

public class Article implements Serializable {
	
	public static final long serialVersionUID = 32538257357242L;
	
	private int aid;
	private String atitle;
	private String acontent;
	private String mid;
	
	public Article() {
	}

	public Article(int aid, String atitle, String acontent, String mid) {
		super();
		this.aid = aid;
		this.atitle = atitle;
		this.acontent = acontent;
		this.mid = mid;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getAtitle() {
		return atitle;
	}

	public void setAtitle(String atitle) {
		this.atitle = atitle;
	}

	public String getAcontent() {
		return acontent;
	}

	public void setAcontent(String acontent) {
		this.acontent = acontent;
	}

	public String getMid() {
		return mid;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}

	@Override
	public String toString() {
		return "Article [aid=" + aid + ", atitle=" + atitle + ", acontent=" + acontent + ", mid=" + mid + "]";
	}
	
	

}
