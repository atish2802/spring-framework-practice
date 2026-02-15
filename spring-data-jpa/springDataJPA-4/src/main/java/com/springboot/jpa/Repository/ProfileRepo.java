package com.springboot.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Profile;

public interface ProfileRepo extends JpaRepository<Profile, Integer>{

}
