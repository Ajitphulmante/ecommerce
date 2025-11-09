package com.sample.ecommerce.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.sample.ecommerce.entity.Role;
import com.sample.ecommerce.entity.User;
import com.sample.ecommerce.repository.UserRepo;

@Component
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService{
	
	@Autowired
	UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Optional<User> user = userRepo.findById(username);
		if (!user.isPresent()) return null;
		
		String[] roleNames = user.get().getRoles().stream()
                .map(Role::getRoleName) 
                .toArray(String[]::new);
		
		return org.springframework.security.core.userdetails.User.withUsername(user.get().getUserName())
				.password(user.get().getPassword())
				.roles(roleNames)
				.build();
	}

}
