package com.posts.cliente;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.posts.modelo.Posts;

@FeignClient(name = "postServiceFeign", url = "https://jsonplaceholder.typicode.com")
public interface PostsClienteFeign {

	@GetMapping("/posts")
	public List<Posts> listarPosts();
	
	@GetMapping("/posts/{id}")
	public Posts findById(@PathVariable("id") Integer id);
}
