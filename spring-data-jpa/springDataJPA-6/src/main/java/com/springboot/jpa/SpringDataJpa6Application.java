package com.springboot.jpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springboot.jpa.entity.Company;
import com.springboot.jpa.entity.Employee;
import com.springboot.jpa.reposetory.CompanyRepo;
import com.springboot.jpa.reposetory.EmployeeRepo;

@SpringBootApplication
public class SpringDataJpa6Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(SpringDataJpa6Application.class, args);
		
		EmployeeRepo employeeRepo = applicationContext.getBean(EmployeeRepo.class);
		CompanyRepo companyRepo = applicationContext.getBean(CompanyRepo.class);
		
		Company company = new Company();
		company.setName("TechNova");
		company.setLocation("Mumbai");
		
		companyRepo.save(company);
		
		Employee e1 = new Employee();
		e1.setName("Atish");
		e1.setRole("junior Dev");
		e1.setCompany(company);
		
		Employee e2 = new Employee();
		e2.setName("Jayesh");
		e2.setRole("Android Dev");
		e2.setCompany(company);
		
		Employee e3 = new Employee();
		e3.setName("Sneha");
		e3.setRole("Tester");
		e3.setCompany(company);
		
		employeeRepo.saveAll(List.of(e1, e2, e3));
		
		System.out.println("Employee and Company saved successfully !");
		
		List<Employee> employes = employeeRepo.findAll();
		employes.forEach(System.out::println);
		
		

	
		
	}

}
