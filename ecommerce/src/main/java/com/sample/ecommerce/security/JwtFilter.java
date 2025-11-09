package com.sample.ecommerce.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Header;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String auth = request.getHeader("Authorization");
		System.out.println("auth :" + auth);
		if (auth!=null && auth.startsWith("Bearer ")) {
			   String token = auth.substring(7);
			   
			   
				    var jws = jwtUtil.validateToken(token);
				    String username = jws.getBody().getSubject();
				    
				    var userDetail = userDetailsService.loadUserByUsername(username);
				    
				    var authToken = new UsernamePasswordAuthenticationToken(userDetail, null,userDetail.getAuthorities());
				    SecurityContextHolder.getContext().setAuthentication(authToken);
			  
		}
		
		doFilter(request, response, filterChain);
		
	}

}
