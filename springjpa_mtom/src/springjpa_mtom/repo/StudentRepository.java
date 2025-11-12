package springjpa_mtom.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import springjpa_mtom.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {
	
	List<Student> findAll();

}
