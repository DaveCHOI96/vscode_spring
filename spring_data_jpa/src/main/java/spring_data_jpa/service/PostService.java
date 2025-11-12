package spring_data_jpa.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import spring_data_jpa.entity.Post;

public interface PostService {
	
	public default Page<Post> list(String keyword, Pageable pageable) {return null;}
	
	public default Post get(Long id) {return null;}
	
	public default Post create(Post post) {return null;}
	
	public default Post update(Long id, Post post) {return null;}
	
	public default void delete(Long id) {};
	

}
