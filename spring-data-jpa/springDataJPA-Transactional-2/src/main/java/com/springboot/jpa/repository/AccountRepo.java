package com.springboot.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Account;

public interface AccountRepo extends JpaRepository<Account, Long>{


}
