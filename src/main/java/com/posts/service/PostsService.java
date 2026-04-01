package com.posts.service;

import java.util.List;

import com.posts.modelo.Posts;

public interface PostsService {

	public List<Posts> findAllPosts();
	
	public Posts findById(Integer id);
}
