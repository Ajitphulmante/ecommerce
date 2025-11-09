package com.sample.ecommerce.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sample.ecommerce.entity.User;
import com.sample.ecommerce.repository.UserRepo;
import com.sample.ecommerce.security.JwtUtil;

@RestController
@ComponentScan(basePackages = "com.sample.ecommerce.*")
public class LoggingController {
	
	 @Autowired
	 UserRepo userRepo;
	 
	 
	 JwtUtil jwtutil;
	 
	 
  
	 public LoggingController(UserRepo userRepo, JwtUtil jwtutil) {
		super();
		this.userRepo = userRepo;
		this.jwtutil = jwtutil;
	}

	@PostMapping("/api/public/register")
	 public ResponseEntity<String> register(@RequestBody User user){
		   
		 Optional<User> existingUser = userRepo.findById(user.getUserName());
		 
		 if (existingUser.isPresent()) {
			   return new ResponseEntity<String>("User name already used",HttpStatus.OK);
		 }
		 
		 userRepo.save(user);
		 return new ResponseEntity<String>("User registered successfully !",HttpStatus.CREATED);
		 
	 }
	 
	 @PostMapping("/api/public/login")
	 public ResponseEntity<String> login(@RequestBody User user){
		 
		 Optional<User> existingUser = userRepo.findById(user.getUserName());
		 
		 if (existingUser.isPresent()) {
			   return new ResponseEntity<String>(jwtutil.generateToken(user.getUserName()),HttpStatus.OK);
		 }
		 
		 return new ResponseEntity<String>("Logging failed",HttpStatus.OK);
		   
	 }
}
