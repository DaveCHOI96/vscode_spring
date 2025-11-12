package jspboard.dto;

import java.io.Serializable;

public class Photo implements Serializable {

	public static final long serialVersionUID = 349802930843920L;

	private int aid;
	private int bid;
	private String afsfname;
	private String linkUrl;
	private String imgUrl;

	public Photo() {
	}

	public Photo(int aid, int bid, String afsfname, String linkUrl, String imgUrl) {
		super();
		this.aid = aid;
		this.bid = bid;
		this.afsfname = afsfname;
		this.linkUrl = linkUrl;
		this.imgUrl = imgUrl;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getAfsfname() {
		return afsfname;
	}

	public void setAfsfname(String afsfname) {
		this.afsfname = afsfname;
	}

	public String getLinkUrl() {
		return linkUrl;
	}

	public void setLinkUrl(String linkUrl) {
		this.linkUrl = linkUrl;
	}

	public String getImgUrl() {
		return imgUrl;
	}

	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

	@Override
	public String toString() {
		return "Photo [aid=" + aid + ", bid=" + bid + ", afsfname=" + afsfname + ", linkUrl=" + linkUrl + ", imgUrl="
				+ imgUrl + "]";
	}

}
