package com.project1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer>{
	Review findByFeedback(String feedback);

}
