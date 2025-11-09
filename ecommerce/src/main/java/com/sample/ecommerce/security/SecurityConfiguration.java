package com.sample.ecommerce.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
 
	  @Bean
	  public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtFilter jwtFilter) throws Exception {
		 
		  http.authorizeHttpRequests(auth -> auth
				  .requestMatchers("/api/public/*").permitAll()
				  .anyRequest().authenticated()
		  );
		  
		  http.csrf(Customizer -> Customizer.disable());
		//  http.formLogin(Customizer.withDefaults());
		//  http.httpBasic(Customizer.withDefaults());
		  http.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
		  return http.build();
	  }
	  
	  @Bean
	  public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource datasource) {
		  return new JdbcUserDetailsManager(datasource);
	  }
}
