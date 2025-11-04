package com.project1.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project1.demo.Entity.User;
import com.project1.demo.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repo;
	
	public void save(User user) {
		repo.save(user);
		}
	public List<User> getAllUser(){
		return repo.findAll();
	}
	public User getUserById(int id) {
		return repo.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		repo.deleteById(id);
	}
	public User getUserByName(String name) {
		return repo.findByName(name);
	}
	public User getUserByEmail(String email) {
		return repo.findByEmail(email);
	}
	public User getUserByPassword(String password) {
		return repo.findByPassword(password);
	}
	

}
