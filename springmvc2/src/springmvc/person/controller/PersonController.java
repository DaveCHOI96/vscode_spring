package springmvc.person.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import springmvc.person.model.Person;
import springmvc.person.service.PersonService;

@Controller("personController")
@RequestMapping("/person")
public class PersonController {
	
	@Autowired
	private PersonService personService;
	
	@GetMapping("/listPerson.do")
	public String listPerson(
			Model model
		) {
		model.addAttribute("personList", personService.listPerson());
		return "listPerson";
	}
	
	@GetMapping("/getPerson.do")
	public String getPerson(
			@RequestParam int pid,
			Model model
		) {
		model.addAttribute("person", personService.getPerson(pid));
		return "getPerson";
	}	
	
	@GetMapping("/insertPersonForm.do")
	public String insertPersonForm(
			@RequestParam(required=false) Integer pid, 
			@RequestParam(required=false) String isEdit, 
			Model model
		) {
		if (isEdit!=null && isEdit.equals("Y")) {
			model.addAttribute("isEdit", isEdit);
			model.addAttribute("person", personService.getPerson(pid));
		}
		return "insertPersonForm";
	}	
	
	@PostMapping("/insertPersonProc.do")
	public String insertPersonProc(
			@ModelAttribute Person person, 
			Model model
		) {
		int result = personService.insertPerson(person);
		model.addAttribute("result", result);
		return "redirect:/person/listPerson.do";
	}		
	
	@PostMapping("/updatePersonProc.do")
	public String updatePersonProc(
			@ModelAttribute Person person, 
			Model model
		) {
		int result = personService.updatePerson(person);
		model.addAttribute("result", result);
		return "redirect:/person/listPerson.do";
	}		
	
	@GetMapping("/deletePersonProc.do")
	public String deletePersonProc(
			@RequestParam Integer pid, 
			Model model
		) {
		int result = personService.deletePerson(pid);
		model.addAttribute("result", result);
		return "redirect:/person/listPerson.do";
	}

}




















