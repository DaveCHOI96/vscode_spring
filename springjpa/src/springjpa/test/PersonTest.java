package springjpa.test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Date;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import springjpa.entity.Person;
import springjpa.service.PersonService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:springjpa/conf/applicationContext.xml")
public class PersonTest {
	
	@Autowired
	private ApplicationContext context;
	
	@Autowired
	private PersonService personService;
	
    @Test
	public void insertPerson() {
		Person person = (Person)context.getBean("person");
		person.setPname("정약용");
		person.setPage(50);
		person.setPregdate(new Date());
		int result = personService.insertPerson(person);
		assertTrue(result>0);
		
	}
	
	//@Test
	public void getPersonList() {
		List<Person> personList = personService.getPersonList();
		System.out.println(personList);
		assertNotNull(personList);
	}
	
	//@Test
	public void getPerson() {
		Person person = personService.getPerson(1);
		System.out.println(person);
		assertNotNull(person);
	}
	
	//@Test
    public void updatePerson() {
		Person person = (Person)context.getBean("person");
		person.setPid(1);
		person.setPname("홍길동수정");
		person.setPage(300);
		person.setPregdate(new Date());
		int result = personService.updatePerson(person);
		assertTrue(result>0);
	}
	
	//@Test
	public void deletePerson() {
		int result = personService.deletePerson(2);
		assertTrue(result>0);
	}

}
