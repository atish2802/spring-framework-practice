package com.springboot.jpa.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.springboot.jpa.entity.Account;
import com.springboot.jpa.repository.AccountRepo;

public class BankTransaction {
	
	@Autowired
	private AccountRepo accountRepo;
	
	
	public void transferMoney(Long senderId, Long receiverId,double amount) {
		Account sender = accountRepo.findById(senderId).orElseThrow();
		Account receiver = accountRepo.findById(receiverId).orElseThrow();
		
		sender.setSalary(sender.getSalary()-amount);
		receiver.setSalary(receiver.getSalary()+amount);
		
		accountRepo.save(sender);
		accountRepo.save(receiver);
		
		if(receiver.getName().equals("sahil")) {
			throw new RuntimeException("Transfer blocked for Sahil!");
		}
				}


}
