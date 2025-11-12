package springjpa_mtom.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import springjpa_mtom.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
	
	//title 호출 //추가 CRUD 
	Optional<Subject> findByTitle(String title);

}
