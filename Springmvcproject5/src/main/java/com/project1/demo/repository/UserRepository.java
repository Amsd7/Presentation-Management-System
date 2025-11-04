package com.project1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	User findByName(String name);
	User findByEmail(String email);
	User findByPassword(String password);
	

}
