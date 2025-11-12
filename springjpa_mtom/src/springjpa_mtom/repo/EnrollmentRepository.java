package springjpa_mtom.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import springjpa_mtom.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long>{

}
