package hellospring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

import hellospring.bean.Hello;

public class HelloSpring {
	public static void main(String[] args) {
		
		//xml 파일을 읽어서 applicationcontext를 만들어준다.
		ApplicationContext context
		  = new GenericXmlApplicationContext("hellospring/conf/beans.xml");
		
		//hello란 id를 가진 bean을 가져와라 (Hello)타입변경
		Hello hello = (Hello)context.getBean("hello");
		
		hello.setMessage("Hello Spring ~!");
		
		System.out.println(hello.getMessage());
	} //main

} //class
