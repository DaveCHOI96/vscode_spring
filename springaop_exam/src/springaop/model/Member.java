package springaop.model;

import java.io.Serializable;

public class Member implements Serializable {
	
	public static final long serialVersionUID = 5943837525253453L;
	
	private String mid;
	private String mname;
	
	public Member() {
	}

	public Member(String mid, String mname) {
		super();
		this.mid = mid;
		this.mname = mname;
	}

	public String getMid() {
		return mid;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}

	public String getMname() {
		return mname;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	@Override
	public String toString() {
		return "Member [mid=" + mid + ", mname=" + mname + "]";
	}
	
	

}
