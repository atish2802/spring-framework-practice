package com.springboot.jpa.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.springboot.jpa.entity.Account;
import com.springboot.jpa.repository.AccountRepo;
import com.springboot.jpa.service.BankService;

@Component
public class AccountRunner implements CommandLineRunner {
		
		@Autowired
		private AccountRepo accountRepo;		
	
		@Autowired
		private  BankService bankservice;		
		
		@Override
		public void run(String... args) throws Exception {
			
			if(accountRepo.count()==0) {
				accountRepo.save(new Account("Atish" , 10000));
				accountRepo.save(new Account("Sahil" , 5000));
				System.out.println("Account Created !");
			}
			
			try {
				bankservice.transferMony(1L, 2L,2000);
			}catch(Exception e) {
				System.out.println("transaction rollback ! "+ e.getMessage());
			}
			
			accountRepo.findAll().forEach(System.out::println);
	}
	

}
