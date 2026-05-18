package com.saraswathi.controller;

import com.saraswathi.dto.UserRequest;
import com.saraswathi.entity.User;
import com.saraswathi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/user")
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest) {

        User user = new User(
                userRequest.getUsername(),
                userRequest.getRole(),
                userRequest.getPassword()
        );

        // encode password here
        user.setPassword(
                passwordEncoder.encode(userRequest.getPassword())
        );

        userRepository.save(user);

        return new ResponseEntity<>("user created", HttpStatus.CREATED);
    }
}