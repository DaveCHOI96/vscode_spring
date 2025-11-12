package springjdbc.test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import springjdbc.model.Person;
import springjdbc.service.PersonService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:/springjdbc/conf/applicationContext.xml")
public class PersonTest {
	
	@Autowired
	private PersonService personService;
	
	@Autowired
	private ApplicationContext applicationContext;
	
//	@Test
//	public void testInsertPerson() {
//		Person person = (Person)applicationContext.getBean("person");
//		person.setPname("강길동");
//		person.setPage(30);
//		int result = personService.insertPerson(person);
//		assertTrue(result>0);
//	}
	
//	@Test
//	public void testSelectPersonList() {
//		assertNotNull(personService.selectPersonList());
//	}
//	
//	@Test
//	public void testSelectPerson() {
//		assertNotNull(personService.selectPerson(1));
//	}
	
	@Test
	public void testUpdatePerson() {
		Person person = (Person)applicationContext.getBean("person");
		person.setPid(1);
		person.setPname("수정홍길동");
		person.setPage(200);
		int result = personService.updatePerson(person);
		assertTrue(result>0);
	}
	
//	@Test
//	public void testDeletePerson() {
//		
//	}
	
	
	

}
