package com.electrostock.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.electrostock.model.AppUser;
import com.electrostock.repo.UserRepository;

@Configuration
public class DataInitializer {
 @Bean CommandLineRunner createOwner(UserRepository users,PasswordEncoder encoder,
  @Value("${APP_OWNER_EMAIL:}") String email,@Value("${APP_OWNER_PASSWORD:}") String password){
  return args->{if(!email.isBlank()&&!password.isBlank()&&!users.existsByEmail(email)){
   AppUser u=new AppUser();u.setName("Shop Owner");u.setEmail(email);u.setPassword(encoder.encode(password));u.setRole(com.electrostock.model.Role.OWNER);
  }};
 }
}
