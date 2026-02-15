package com.springboot.jpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.springboot.jpa.Repository.ProfileRepo;
import com.springboot.jpa.Repository.UserRepo;
import com.springboot.jpa.entity.Profile;
import com.springboot.jpa.entity.User;

@SpringBootApplication
public class SpringDataJpa4Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringDataJpa4Application.class, args);
		
		ProfileRepo profileRepo = applicationContext.getBean(ProfileRepo.class);
		UserRepo userRepo = applicationContext.getBean(UserRepo.class);	
		
		Profile profile = new Profile();
		
		profile.setPhone("12345");
		profile.setGender("Male");
		
		User user = new User();
		
		user.setName("Atish");
		user.setCity("Vapi");
		user.setAbout("Back end Developer");
		user.setProfile(profile);
		
		profileRepo.save(profile);
		userRepo.save(user);
		
		System.out.println("User and Profile saved successfully!");
		
		List<User> users = userRepo.findAll();
		users.forEach(System.out::println);
		
	}

}
