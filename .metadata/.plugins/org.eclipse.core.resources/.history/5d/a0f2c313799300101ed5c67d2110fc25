package springjpa.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope
@Entity
@Table(name="PERSON")
public class Person implements Serializable{
	
	public static final long serialVersionUID = 59235835882242L;
	
	@Id //Primary Key
	@GeneratedValue(strategy = GenerationType.SEQUENCE) //시퀀스로 값을 자동 생성
	private int pid;
	
	@Column(name="PNAME") //프라퍼티명과 컬럼명이 다르면 명시
	private String pname;
	
	private int page;
	
	@Temporal(TemporalType.DATE)
	private Date pregdate;
	
	public Person() {
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public Date getPregdate() {
		return pregdate;
	}

	public void setPregdate(Date pregdate) {
		this.pregdate = pregdate;
	}

	@Override
	public String toString() {
		return "Person [pid=" + pid + ", pname=" + pname + ", page=" + page + ", pregdate=" + pregdate + "]";
	}
	
	
	

}
