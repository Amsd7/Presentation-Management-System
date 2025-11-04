package com.project1.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project1.demo.Entity.Presentation;
import com.project1.demo.repository.PresentationRepository;

@Service
public class PresentationService {
	@Autowired
	private PresentationRepository repo;
	
	public void save(Presentation presentation) {
		repo.save(presentation);
	}
	public List<Presentation> getAllPresentation(){
		return repo.findAll();
		}
	public Presentation getPresentationById(int id) {
		return repo.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		repo.deleteById(id);
	}
	public Presentation getPresentationByTitle(String title) {
		return repo.findByTitle(title);
	}

}
