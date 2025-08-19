package com.ecommerce.userservice.controller;

import java.util.List;


import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.userservice.entity.Payment;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.service.UserDetails;

import ch.qos.logback.classic.Logger;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class UserController {
	@Autowired
	private UserDetails service;

	private org.slf4j.Logger logger=LoggerFactory.getLogger(UserController.class);
	@GetMapping("/user")
	public List<User> getUserList(){
		
		return service.getUserList();
		
	}
	
	@GetMapping("/user/{id}")
	@CircuitBreaker(name="productBreaker", fallbackMethod="productFallBack")
	public User getUserById(@PathVariable("id") int userId) {
		return service.getUserById(userId);
		
	}
	public User productFallBack(int userId,Exception ex) {
		logger.info("FallBack is Excecuted beacuse service is down:" +ex.getMessage());
	 User user=new User();
	user.setName("dummy");
	user.setEmail("dummy@gmail.com");
	user.setAbout("this user is created beause service is down");
	user.setUserId(5);
	 
		return user ;
		
	}

	@PostMapping("/adduser")
	public User addUser(@RequestBody User user) {
		return service.addUser(user);
		
	}
	@GetMapping("/paymentDetail/{id}")
	 public Mono<Payment> callServiceA(@PathVariable("id")String id) {
	        return  service.callServiceA(id);
	    }
	@GetMapping("/allPaymentDetail")
	   public Flux<Payment> callServiceB(){
	    	return service.callServiceB();
		
	    	
	    	
	    }
}
