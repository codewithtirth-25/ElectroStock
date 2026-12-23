package com.electrostock.controller;

import com.electrostock.model.AppUser;
import com.electrostock.model.Role;
import com.electrostock.repo.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('OWNER')")
public class UserController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    public UserController(UserRepository users, PasswordEncoder encoder) {
        this.users = users; this.encoder = encoder;
    }
    @GetMapping
    public List<Map<String,Object>> all() {
        return users.findAll().stream().map(u -> Map.<String,Object>of(
            "id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name()
        )).toList();
    }
    @PostMapping
    public Map<String,Object> createStaff(@RequestBody Map<String,String> body) {
        String name=body.getOrDefault("name","").trim();
        String email=body.getOrDefault("email","").trim().toLowerCase();
        String password=body.getOrDefault("password","");
        if(name.isBlank() || email.isBlank() || password.length()<8)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name, email and password (minimum 8 characters) are required");
        if(users.existsByEmail(email))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");
        AppUser u=new AppUser(); u.setName(name); u.setEmail(email);
        u.setPassword(encoder.encode(password)); u.setRole(Role.STAFF); users.save(u);
        return Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name());
    }
}
