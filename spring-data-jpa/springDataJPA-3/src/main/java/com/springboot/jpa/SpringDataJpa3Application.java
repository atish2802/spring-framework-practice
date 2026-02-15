package com.springboot.jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.springboot.jpa.entity.Employee;
import com.springboot.jpa.reposetory.EmployeeRepo;

@SpringBootApplication
public class SpringDataJpa3Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringDataJpa3Application.class, args);
		
		 EmployeeRepo employeeRepo = context.getBean(EmployeeRepo.class);
		 		 
		 
		 //add emp
		 
		 Employee emp1 = new Employee();
		 
		 emp1.seteName("Chetan");
		 emp1.seteDepartment("Account");
		 emp1.setePosition("Seniour");
		 emp1.seteSalary(18759);
		 
		 
		 Employee emp2 = new Employee();
		 emp2.seteName("Subhash");
		 emp2.seteDepartment("Operater");
		 emp2.setePosition("Intern");
		 emp2.seteSalary(14700);
		 
		 
		 employeeRepo.save(emp1);
		 employeeRepo.save(emp2);
		 
		
		 //find by id 
		 
		 System.out.println("Find the employee using id ");
		 
		 List<Employee> optional = employeeRepo.findById(1);
		 
		 if(optional.equals(optional)) {
			 Employee employee = optional.get(1);
			 System.out.println(employee);
		 }else {
			 System.out.println("Employee not Found ! ");
		 }
		 
		 //update user 
		 
		System.out.println("Update users details ");
		 
		Employee employee = employeeRepo.findById(1).get(0);
		
		employee.seteName("Ravi");
		employee.seteDepartment("Cantien Encharge");
		
		employeeRepo.save(employee);
		
		
		//delete user
		
		System.out.println("User Delete ");
		
		employeeRepo.deleteById(2);
		System.out.println("User Deleted ! ");
	

		 //show all data 
		 System.out.println("All Employees ");
		 
		 List<Employee> all = employeeRepo.findAll();
		 all.forEach(System.out::println);


		 
		 
		
	}
	

}
