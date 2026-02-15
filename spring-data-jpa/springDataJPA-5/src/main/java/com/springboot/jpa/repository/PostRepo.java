package com.springboot.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.Post;

public interface PostRepo extends JpaRepository<Post, Integer>{

}
