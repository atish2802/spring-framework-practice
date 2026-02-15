package com.springboot.jpa.service;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springboot.jpa.entity.Account;
import com.springboot.jpa.repository.AccountRepo;

@Service
public class BankService {
	
	@Autowired
	private AccountRepo accountRepo;
	
	@Transactional
	public void transferMony(Long senderId, Long receiverId , double amount) {
		
		Account sender = accountRepo.findById(senderId).orElseThrow();
		Account receiver = accountRepo.findById(receiverId).orElseThrow();
		
		sender.setBalance(sender.getBalance()-amount);
		receiver.setBalance(receiver.getBalance()+amount);
		
		accountRepo.save(sender);
		accountRepo.save(receiver);
		
		
		if(receiver.getOwner().equals("sahil")) {
			throw new RuntimeException("Transfer blocked for sahil ! ");
			
		}
		
	}
}
