package com.project1.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project1.demo.Entity.Review;
import com.project1.demo.repository.ReviewRepository;

@Service
public class ReviewService {
	@Autowired
	private ReviewRepository repo;
	
	public void save(Review review) {
		repo.save(review);
	}
	public List<Review> getAllUser(){
		return repo.findAll();
	}
	public Review getReviewById(int id) {
		return repo.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		repo.deleteById(id);
	}
	public Review getReviewByFeedback(String feedback) {
		return repo.findByFeedback(feedback);
	}

}
