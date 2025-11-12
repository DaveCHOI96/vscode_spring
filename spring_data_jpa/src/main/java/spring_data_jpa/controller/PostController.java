package spring_data_jpa.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import spring_data_jpa.entity.Post;
import spring_data_jpa.service.PostService;

@Controller("postController")
@RequestMapping("/posts")
public class PostController {
	
	@Autowired
	private PostService postService;
	
	@GetMapping("/")
	public String list(
	  @RequestParam(required=false) String keyword,
	  @RequestParam(defaultValue="0") int page,
	  @RequestParam(defaultValue="10") int size,
	  Model model	  
	) {
		
	PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
	Page<Post> posts = postService.list(keyword, pageRequest);
	model.addAttribute("posts", posts);
	model.addAttribute("keyword", keyword);
	
	return "posts/list";
	
  }
	@GetMapping("/createForm")
	public String createForm(Model model) {
		model.addAttribute("post", new Post());
		return "posts/createForm";
	}
	
	@PostMapping("/create")
	public String create(@Valid @ModelAttribute Post post, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return "createForm";
		}
		postService.create(post);
		return "redirect:/posts/";
	}
	
	@GetMapping("/{id}")
	public String get(@PathVariable Long id, Model model) {
		model.addAttribute("post", postService.get(id));
		return "posts/get";
	}
	
	@GetMapping("/{id}/update")
	public String updateForm(@PathVariable Long id, Model model) {
		model.addAttribute("post", postService.get(id));
		return "posts/createForm";
	}
	
	@PostMapping("/create/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute Post post, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return "posts/createForm";
		} else {
			postService.update(id, post);
			return "redirect:/posts/" + id;
		}
		
	}
	
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		postService.delete(id);
		return "redirect:/posts/";
	}
	

}
