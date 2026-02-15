package com.springboot.jpa.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.springboot.jpa.Service.BankTransaction;
import com.springboot.jpa.entity.Account;
import com.springboot.jpa.repository.AccountRepo;

public class AccountRunner implements CommandLineRunner {

	@Autowired
	private AccountRepo accountRepo;
	
	@Autowired
	private BankTransaction bankTransaction;
	
	
	@Override
	public void run(String... args) throws Exception {
	
		if(accountRepo.count()==0) {
			accountRepo.save(new Account("Atish" , 10000));
			accountRepo.save(new Account("sahil" , 5000));
			System.out.println("Account created successfully !");
			
		}
		
		try {
			bankTransaction.transferMoney(1L, 2L, 2000);
			
		}catch(Exception e) {
			System.out.println("Transaction roll Back "+e.getMessage());
		}
	}

}
