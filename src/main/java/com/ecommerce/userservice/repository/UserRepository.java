package com.ecommerce.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.userservice.entity.User;

import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {


}
