package springjpa_mtom.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import springjpa_mtom.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("students", studentService.listStudent());
		model.addAttribute("subjects", studentService.listSubject());
		model.addAttribute("enrollments", studentService.listEnrollment());
		return "index";
	}
	
	@GetMapping("/students")
	public String students(Model model) {
		model.addAttribute("students", studentService.listStudent());
		model.addAttribute("subjects", studentService.listSubject());
		return "students";
	}
	
	@PostMapping("/students/add")
	public String addStudent(@RequestParam String name) {
		studentService.addStudent(name);
		return "redirect:/students";
	}
	
	@PostMapping("/subjects/add")
	public String addSubject(@RequestParam String title) {
		studentService.addSubject(title);
		return "redirect:/subjects";
	}
	
	@PostMapping("/enroll")
	public String enroll(
	   @RequestParam Long studentId,
	   @RequestParam Long subjectId,
	   @RequestParam String enrolledDate
	) {
		LocalDate date = LocalDate.parse(enrolledDate);
		studentService.enroll(studentId, subjectId, date);
		return "redirect:/";
	}
} //class
