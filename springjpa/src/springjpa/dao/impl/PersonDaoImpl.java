package springjpa.dao.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;


import org.springframework.stereotype.Repository;
import org.springframework.test.context.ContextConfiguration;

import springjpa.dao.PersonDao;
import springjpa.entity.Person;

@Repository("personDao")
@ContextConfiguration("classpath:springjpa/conf/applicationContext.xml")
public class PersonDaoImpl implements PersonDao {
	
	
	@PersistenceContext
	private EntityManager em;
	
	
	@Override
	public List<Person> getPersonList() {
		String jpql = "from Person order by pid desc";
		return em.createQuery(jpql).getResultList();
	}
	
	@Override
	public Person getPerson(int pid) {
		return em.find(Person.class, pid);
	}
	
	@Override
	@Transactional
	public int insertPerson(Person person) {
			em.persist(person);	
			return 1;
	}
	
	@Override
	@Transactional
	public int updatePerson(Person person) {
		em.merge(person);
		return 1;
	}
	
	@Override
	@Transactional
	public int deletePerson(int pid) {
		Person person = getPerson(pid);
		em.remove(person);
		return 1;
	}
	

}
