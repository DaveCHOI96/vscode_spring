package spring_data_jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import spring_data_jpa.entity.Post;



public interface PostRepository extends JpaRepository<Post, Long>{
	
	Page<Post> findByTitleContaining(String keyword, Pageable pageable);

}
