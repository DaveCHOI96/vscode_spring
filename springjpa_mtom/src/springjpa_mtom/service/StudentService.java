package springjpa_mtom.service;

import java.time.LocalDate;
import java.util.List;

import springjpa_mtom.entity.Enrollment;
import springjpa_mtom.entity.Student;
import springjpa_mtom.entity.Subject;

public interface StudentService {
	
	public default List<Student> listStudent() {return null;}
	
	public default List<Subject> listSubject() {return null;}
	
	public default List<Enrollment> listEnrollment() {return null;}
	
	public default Student addStudent(String name) {return null;}
	
	public default Subject addSubject(String title) {return null;}
		
	public default Enrollment enroll(Long studentId, Long subjectId, LocalDate date) {return null;}
	

}
