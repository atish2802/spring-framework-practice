package com.springboot.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springboot.jpa.Dao.UserRepository;
import com.springboot.jpa.entities.User;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		
		
		
		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);
		
		UserRepository userRepository = context.getBean(UserRepository.class);
		
		User user = new User();
		
		user.setName("Bhavesh");
		user.setCity("Vapi");
		user.setStatus("success");
		
		
		User save = userRepository.save(user);
		
		System.out.println(save);
		}

}
