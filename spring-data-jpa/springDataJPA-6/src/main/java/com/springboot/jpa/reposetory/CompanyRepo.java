package com.springboot.jpa.reposetory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Company;

public interface CompanyRepo extends JpaRepository<Company, Integer>{
}
