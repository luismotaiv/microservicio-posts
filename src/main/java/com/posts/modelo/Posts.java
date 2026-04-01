package com.posts.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Posts {

	private Posts posts;
	
	private int userId;
	private int id;
	private String title;
	private String body;
	
	//CONSTRUCTOR
	public Posts(Posts posts, int userId) {
		super();
		this.posts = posts;
		this.userId = userId;
	}
}
