package com.ecommerce.userservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.ecommerce.userservice.entity.Payment;
import com.ecommerce.userservice.entity.Product;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.exception.ResourceNotFoundException;
import com.ecommerce.userservice.repository.UserRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserDetails {
	@Autowired
	private UserRepository repository;
	@Autowired
	private WebClient webClient;

	@Autowired(required = true)

	private RestTemplate restTemplate;

	private Logger logger = LoggerFactory.getLogger(UserDetails.class);

	public List<User> getUserList() {

		return repository.findAll();

	}

	public  User getUserById(int userId) {
		System.out.println("shubahngi");
	
		
	
		
		  	User user = repository.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException("User with given id is not found on server !!:" + userId));
			
			  Product productUser =restTemplate.getForObject("http://localhost:8082/consumer/product/" + userId, Product.class); 
			  logger.info("{}", productUser); 
			  user.setProduct(productUser);
			 
	

        
		return user;


	}

	public User addUser(User user) {
		return repository.save(user);

	}
    public Mono<Payment> callServiceA(String id) {
    	
    	//http://book-gng252abig:8086/v1/payment/687a6816a47b85891fa2297e
    	System.out.println("call service A");
        return webClient.get()
                .uri("http://book-gng252abig:8086/v1/payment/"+id) // Replace with Service A's endpoint
                .retrieve()
                .bodyToMono(Payment.class); // Map the response to your desired object
    }
   
    public Flux<Payment> callServiceB(){
    	return webClient.get()
                .uri("http://book-gng252abig:8086/v1/payment").retrieve()
                .bodyToFlux(Payment.class);
	
    	
    	
    }
	
}
