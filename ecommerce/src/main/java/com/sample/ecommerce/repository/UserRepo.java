package com.sample.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.ecommerce.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, String>{

}
