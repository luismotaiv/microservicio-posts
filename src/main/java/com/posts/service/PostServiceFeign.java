package com.posts.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.posts.cliente.PostsClienteFeign;
import com.posts.modelo.Posts;

import lombok.RequiredArgsConstructor;

@Service("postServiceFeign")
@Primary
@RequiredArgsConstructor
public class PostServiceFeign implements PostsService {

	private final PostsClienteFeign clienteFeign;
	
	@Override
	public List<Posts> findAllPosts() {
		return clienteFeign.listarPosts()
				.stream()
				.map(p -> new Posts(p,1))
				.collect(Collectors.toList());
	}

	@Override
	public Posts findById(Integer id) {
		return clienteFeign.findById(id);
	}

}
