package springjpa_mtom.entity;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(
	name="ENROLLMENT", 
	uniqueConstraints=@UniqueConstraint(name="UK_STUDENT_SUBJECT"
	, columnNames= {"STUDENT_ID", "SUBJECT_ID"})) //복합키 설정
//다 : 다 mapping
public class Enrollment implements Serializable {
	
	public static final long serialVersionUID = 592582757252L;
	
	@Id
	@SequenceGenerator(name="seq_enrollment_generator", sequenceName="SEQ_ENROLLMENT")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seq_enrollment_generator")
	private Long id;
	
	//enrollment 정보는 필요할때 가져와라! LAZY
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="STUDENT_ID", foreignKey=@ForeignKey(name="FK_ENROLL_STUDENT"))
	private Student student;
	
	@ManyToOne(optional=false, fetch=FetchType.LAZY)
	@JoinColumn(name="SUBJECT_ID", foreignKey=@ForeignKey(name="FK_ENROLL_SUBJECT"))
	private Subject subject;
	
	@Column(name="ENROLLED_DATE")
	private LocalDate enrolledDate;
	
	public Enrollment() {
	}

	public Enrollment(Student student, Subject subject, LocalDate enrolledDate) {
		this.student = student;
		this.subject = subject;
		this.enrolledDate = enrolledDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public LocalDate getEnrolledDate() {
		return enrolledDate;
	}

	public void setEnrolledDate(LocalDate enrolledDate) {
		this.enrolledDate = enrolledDate;
	}


	
	
	
	
	
	

} //class
