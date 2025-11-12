package springdi_anno.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("tv")
public class TV {
	
	//tv가 스피커를 필요로 할때 자동으로 만들어준다 autowired
	@Autowired 
	//스피커 종류 식별 
	@Qualifier("samsungspeaker")
	private Speaker speaker; 
	
	public TV() {
		System.out.println("TV객체 생성됨!");
	}

	public Speaker getSpeaker() {
		return speaker;
	}

	public void setSpeaker(Speaker speaker) {
		this.speaker = speaker;
	}

	@Override
	public String toString() {
		return "TV [speaker=" + speaker + "]";
	}
	

}
