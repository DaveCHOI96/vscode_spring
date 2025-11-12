package springjpa_mtom.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import springjpa_mtom.entity.Enrollment;
import springjpa_mtom.entity.Student;
import springjpa_mtom.entity.Subject;
import springjpa_mtom.repo.EnrollmentRepository;
import springjpa_mtom.repo.StudentRepository;
import springjpa_mtom.repo.SubjectRepository;
import springjpa_mtom.service.StudentService;

@Service("studentService")
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository studentRepo;
	private final SubjectRepository subjectRepo;
	private final EnrollmentRepository enrollmentRepo;
	

	public StudentServiceImpl(StudentRepository studentRepo, SubjectRepository subjectRepo,
			EnrollmentRepository enrollmentRepo) {
		super();
		this.studentRepo = studentRepo;
		this.subjectRepo = subjectRepo;
		this.enrollmentRepo = enrollmentRepo;
	}
		
	@Override
	public List<Student> listStudent() {
		return studentRepo.findAll();
	}
	
	@Override
	public List<Subject> listSubject() {
		return subjectRepo.findAll();
	}
	@Override
	public List<Enrollment> listEnrollment() {
		return enrollmentRepo.findAll();
	}
	
	@Override
	public Student addStudent(String name) {
		return studentRepo.save(new Student(name));
	}
	
	@Override
	public Subject addSubject(String title) {
		return subjectRepo.findByTitle(title).orElseGet(() -> subjectRepo.save(new Subject(title)));
	}
	
	@Override
	public Enrollment enroll(Long studentId, Long subjectId, LocalDate date) {
		Student student = studentRepo.findById(studentId).orElseThrow();
		Subject subject = subjectRepo.findById(subjectId).orElseThrow();
		Enrollment enrollment = new Enrollment(student, subject, date);
		return enrollmentRepo.save(enrollment);
	}
	
}
