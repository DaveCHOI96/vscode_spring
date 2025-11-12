package spring_data_jpa.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spring_data_jpa.entity.Post;
import spring_data_jpa.repository.PostRepository;
import spring_data_jpa.service.PostService;

@Service("postService")
@Transactional
public class PostServiceImpl implements PostService {
	
	@Autowired
	private PostRepository postRepository;
	
	@Transactional(readOnly=true)
	@Override
	public Page<Post> list(String keyword, Pageable pageable) {
		if (keyword!=null && !keyword.isBlank()) {
			return postRepository.findByTitleContaining(keyword, pageable);
		} else {
			return postRepository.findAll(pageable);
		}
	}
	
	@Transactional(readOnly=true)
	@Override
	public Post get(Long id) {
		return postRepository.findById(id).orElseThrow(
		  () -> new IllegalArgumentException("Post Not Found :" + id)		
		);
	}
	
	@Override
	public Post create(Post post) {
		return postRepository.save(post);
	}
	
	@Override
	public Post update(Long id, Post newPost) {
		Post oldPost = get(id);
		oldPost.setTitle(newPost.getTitle());
		oldPost.setContent(newPost.getContent());
		postRepository.save(oldPost);
		return oldPost;
	}
	
	@Override
	public void delete(Long id) {
		postRepository.deleteById(id);
	}

} //class
