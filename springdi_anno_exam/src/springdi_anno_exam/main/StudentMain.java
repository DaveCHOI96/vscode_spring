package springdi_anno_exam.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

import springdi_anno_exam.bean.Score;
import springdi_anno_exam.bean.Student;

public class StudentMain {
	public static void main(String[] args) {
		
		ApplicationContext context 
		= new GenericXmlApplicationContext("springdi_xml_exam/conf/applicationContext.xml");
		
		printScore((Student)context.getBean("student"), "홍길동", 100, 100, 100);
		printScore((Student)context.getBean("student"), "강감찬", 90, 90, 90);
		printScore((Student)context.getBean("student"), "이순신", 80, 80, 80);
	}

	private static void printScore(Student student, String name, int kor, int eng, int math) {
		student.setName(name);
		Score score = student.getScore();
		score.setKor(kor);
		score.setEng(eng);
		score.setMath(math);
		score.setSum(score.getKor()+score.getEng()+score.getMath());
		score.setAvg(score.getSum()/3);
		student.setScore(score);
		System.out.println(student);
	}

	

	

}
