package com.project1.demo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project1.demo.Entity.Presentation;
import com.project1.demo.Entity.Review;
import com.project1.demo.Entity.User;
import com.project1.demo.repository.PresentationRepository;
import com.project1.demo.repository.ReviewRepository;
import com.project1.demo.repository.UserRepository;

@RestController
@RequestMapping("/")
public class PresentationController {
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private PresentationRepository presentationRepo;
	@Autowired
	private ReviewRepository reviewRepo;
	
	//user
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return userRepo.save(user);
	}
	@PostMapping("/login")
	public String login(@RequestParam String email,@RequestParam String password) {
		User user=userRepo.findByEmail(email);
		if(user!=null&&user.getPassword().equals(password)) {
			return "Login successful" +user.getRole();
		}
		return "Invalid Credentials";
	}
	
	//presentation
	@PostMapping("/presentation/upload")
	public Presentation uploadpresentation(@RequestParam String title,@RequestParam String description,@RequestParam String filepath,@RequestParam int userid) {
		User user=userRepo.findById(userid).orElse(null);
		Presentation p=new Presentation();
		p.setTitle(title);
		p.setDescription(description);
		p.setFile_path(filepath);
		p.setStatus("uploaded");
		p.setUploadAt(LocalDateTime.now());
		p.setUser(user);
		return presentationRepo.save(p);
	}
	
	@GetMapping("/presentation/all")
	public List<Presentation> getAllPresentations(){
		return presentationRepo.findAll();
	}
	
	//review
	@PostMapping("/review/submit")
	public Review submitReview(@RequestParam int presentationid,@RequestParam int reviewerid,@RequestParam String feedback,@RequestParam String status) {
		Presentation p=presentationRepo.findById(presentationid).orElse(null);
		User reviewer=userRepo.findById(reviewerid).orElse(null);
		Review r= new Review();
		r.setPresentation(p);
		r.setReviewer(reviewer);
		r.setFeedback(feedback);
		r.setStatus(status);
		r.setUploadedAt(LocalDateTime.now());
		return reviewRepo.save(r);
	}
	
	@GetMapping("/review/all")
	public List<Review> getAllReview(){
		return reviewRepo.findAll();
	}
}
