package com.posts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.posts.modelo.Posts;
import com.posts.service.PostsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PostsController {

    /* private final PostsService service;

    public PostsController(@Qualifier("postServiceFeign") PostsService service) {
        this.service = service;
    } */
    
    @Qualifier("postServiceFeign")
    private final PostsService service;

    @GetMapping("/posts")
    public List<Posts> listarPosts() {
        return service.findAllPosts();
    }
    
    @GetMapping("/posts/{id}")
    public Posts findByIdPosts(@PathVariable Integer id) {
    	return service.findById(id);
    }
}
