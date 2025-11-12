package springjpa_mtom.entity;

import java.io.Serializable;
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
@Table(name="SUBJECT")
public class Subject implements Serializable{
	
	public static final long serialVersionUID = 2359348534858383L;
	
	@Id
	@SequenceGenerator(name="seq_subject_generator", sequenceName="SEQ_SUBJECT")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seq_subject_generator")
	private Long id;
	
	@Column(nullable=false, length=100, unique=true)
	private String title;
	
	@OneToMany(mappedBy="subject", cascade=CascadeType.ALL, orphanRemoval=true)
	private Set<Enrollment> enrollments = new LinkedHashSet<Enrollment>();
	
	public Subject() {
	}
	
	public Subject(String title) {
		this.title = title;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Set<Enrollment> getEnrollments() {
		return enrollments;
	}

	public void setEnrollments(Set<Enrollment> enrollments) {
		this.enrollments = enrollments;
	}
	
	
	

}
