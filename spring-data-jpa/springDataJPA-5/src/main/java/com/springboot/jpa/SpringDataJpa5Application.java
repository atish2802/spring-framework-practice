package com.springboot.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springboot.jpa.entity.Post;
import com.springboot.jpa.entity.User;
import com.springboot.jpa.repository.PostRepo;
import com.springboot.jpa.repository.UserRepo;

@SpringBootApplication
public class SpringDataJpa5Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(SpringDataJpa5Application.class, args);
		
		UserRepo userRepo = applicationContext.getBean(UserRepo.class);
		
		
		User user = new User();
		
		user.setName("Atish");
		user.setCity("vapi");
		user.setAbout("backend devloper");
		
		
		Post post1 = new Post();
		post1.setTitle("Learning JPA");
		post1.setContent("JPA is Awesome!");
		post1.setUser(user);
		
		
		Post post2 = new Post();
		post2.setTitle("Learning ORM");
		post2.setContent("ORM is Awesome !");
		post2.setUser(user);
		
		user.getPosts().add(post1);
		user.getPosts().add(post2);
		
		userRepo.save(user);
		
		System.out.println("User and post saved successfully");
		
	
	}

}
