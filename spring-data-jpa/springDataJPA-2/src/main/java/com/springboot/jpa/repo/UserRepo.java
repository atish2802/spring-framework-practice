package com.springboot.jpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.springboot.jpa.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
	List<User> findByName(String name);
	
	List<User> findByCity(String city);
	List<User> findByNameAndCity(String name , String city);
	List<User> findByNameContaining(String keyword);
	List<User> findByCityStartingWith(String prefix);
	
	//JPQL Query 
	@Query("select u From User u where u.city = :city")
	public List<User> getUserByCity(@Param("city") String city); 
	
	@Query("select u.name From User u")
	List<Object[]> getUsersName();
	
	
	//Native SQL
	@Query(value = "select * from user" , nativeQuery = true)
	List<User> getAllUserNative();

}
