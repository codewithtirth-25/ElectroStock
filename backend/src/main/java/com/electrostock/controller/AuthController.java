package com.electrostock.controller;

import com.electrostock.model.AppUser;
import com.electrostock.repo.UserRepository;
import com.electrostock.security.JwtService;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  AppUser u=users.findByEmail(body.getOrDefault("email","")).orElse(null);
  if(u==null||!encoder.matches(body.getOrDefault("password",""),u.getPassword()))return ResponseEntity.status(401).body(Map.of("message","Invalid email or password"));
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),u.getRole().name()),"user",Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name())));
 }
}
