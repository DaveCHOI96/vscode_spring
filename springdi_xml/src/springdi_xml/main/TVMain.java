package springdi_xml.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

import springdi_xml.bean.TV;

public class TVMain {
	
	private ApplicationContext context;
	
	public TVMain() {
		this.context = new GenericXmlApplicationContext("springdi_xml/conf/applicationContext.xml");
	}
	
	public static void main(String[] args) {
		
		TVMain tvMain = new TVMain();
		
		TV tv_constructor = (TV)tvMain.context.getBean("tv_constructor");
		System.out.println(tv_constructor);
		
		TV tv_constructor2 = (TV)tvMain.context.getBean("tv_constructor");
		System.out.println(tv_constructor2);
		
		//스프링은 별도의 scope설정을 하지 않으면 모든 빈을 싱글턴으로 생성함
		//speaker, tv_constructor 빈은 싱글턴 (scope="singleton")
		System.out.println(tv_constructor.equals(tv_constructor2));
		System.out.println(tv_constructor.hashCode()==tv_constructor2.hashCode());
		System.out.println(tv_constructor.getSpeaker().equals(tv_constructor2.getSpeaker()));
		System.out.println(tv_constructor.getSpeaker().hashCode()==tv_constructor2.getSpeaker().hashCode());
		
		TV tv_setter = (TV)tvMain.context.getBean("tv_setter");
		System.out.println(tv_setter);
		
		TV tv_setter2 = (TV)tvMain.context.getBean("tv_setter");
		System.out.println(tv_setter2);
		
		//scope이 prototype으로 설정되어 있으므로 매번 새로운 빈을 생성함
		System.out.println(tv_setter.equals(tv_setter2));
		System.out.println(tv_setter.hashCode()==tv_setter2.hashCode());
		
		System.out.println(tv_setter.getName());
		tv_setter.getParts().stream().forEach(System.out::println);
		tv_setter.getColors().stream().forEach(System.out::println);
		tv_setter.getYearPrice().entrySet().stream().forEach(System.out::println);
		tv_setter.getSpec().entrySet().stream().forEach(System.out::println);
		 
		
	} //main

} //class
