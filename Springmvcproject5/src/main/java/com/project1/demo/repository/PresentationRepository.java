package com.project1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.Presentation;


public interface PresentationRepository extends JpaRepository<Presentation, Integer> {
	Presentation findByTitle(String Title);

    
    
}

