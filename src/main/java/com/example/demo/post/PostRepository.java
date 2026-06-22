package com.example.demo.post;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.user.User;

public interface PostRepository extends JpaRepository<Post,Long> {
	
	List<Post> findByUserOrderByCreatedAtDesc(User user);

	
	List<Post> findAllByOrderByCreatedAtDesc();

}
