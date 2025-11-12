package springjpa_mtom.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENT")
public class Student implements Serializable {
	
	public static final long serialVersionUID = 5836368524234L;
	
	@Id
	@SequenceGenerator(name="seq_student_generator", sequenceName="SEQ_STUDENT")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seq_student_generator")
	private Long id;
	
	@Column(nullable=false, length=100)
	private String name;
	
	@OneToMany(mappedBy="student", cascade=CascadeType.ALL, orphanRemoval=true)
	private Set<Enrollment> enrollments = new LinkedHashSet<Enrollment>();
	
	public Student() {
	}
	
	public Student(String name) {
		this.name = name;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Enrollment> getEnrollments() {
		return enrollments;
	}

	public void setEnrollments(Set<Enrollment> enrollments) {
		this.enrollments = enrollments;
	}
	
    //편의 메서드, subject와 student 사이에 enrollment로 연결시킨
	public void enroll(Subject subject, LocalDate date, Integer score) {
		Enrollment e = new Enrollment(this, subject, date);
		enrollments.add(e);
		subject.getEnrollments().add(e);
	}

} //class
