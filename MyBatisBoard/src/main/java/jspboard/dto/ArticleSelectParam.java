package jspboard.dto;

import java.io.Serializable;

public class ArticleSelectParam implements Serializable {

	public static final long serialVersionUID = 328947392434L;

	private String bid;
	private String searchWord;
	private boolean isLatest;
	private int startRownum;
	private int endRownum;
	private int latestArticleLimit;

	public ArticleSelectParam() {
	}

	public ArticleSelectParam(String bid, String searchWord, boolean isLatest, int startRownum, int endRownum,
			int latestArticleLimit) {
		this.bid = bid;
		this.searchWord = searchWord;
		this.isLatest = isLatest;
		this.startRownum = startRownum;
		this.endRownum = endRownum;
		this.latestArticleLimit = latestArticleLimit;
	}

	public String getBid() {
		return bid;
	}

	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getSearchWord() {
		return searchWord;
	}

	public void setSearchWord(String searchWord) {
		this.searchWord = searchWord;
	}

	public boolean isLatest() {
		return isLatest;
	}

	public void setLatest(boolean isLatest) {
		this.isLatest = isLatest;
	}

	public int getStartRownum() {
		return startRownum;
	}

	public void setStartRownum(int startRownum) {
		this.startRownum = startRownum;
	}

	public int getEndRownum() {
		return endRownum;
	}

	public void setEndRownum(int endRownum) {
		this.endRownum = endRownum;
	}

	public int getLatestArticleLimit() {
		return latestArticleLimit;
	}

	public void setLatestArticleLimit(int latestArticleLimit) {
		this.latestArticleLimit = latestArticleLimit;
	}

	@Override
	public String toString() {
		return "ArticleSelectParam [bid=" + bid + ", searchWord=" + searchWord + ", isLatest=" + isLatest
				+ ", startRownum=" + startRownum + ", endRownum=" + endRownum + ", latestArticleLimit="
				+ latestArticleLimit + "]";
	}

}
