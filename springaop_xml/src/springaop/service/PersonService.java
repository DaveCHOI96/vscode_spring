package springaop.service;

import java.util.List;

import springaop.model.Person;

public interface PersonService {
	
	public default List<Person> listPerson() {return null;}
	
	public default Person getPerson(int pid) {return null;}
	
	public default int insertPerson(Person pserson) {return 0;}
	
	public default int updatetPerson(Person pserson) {return 0;}
	
	public default int deletePerson(int pid) {return 0;}

}
