package com.amazon.auth.service;

import com.amazon.auth.dto.RegisterRequest;
import com.amazon.auth.entity.User;
import com.amazon.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,PasswordEncoder passwordEncoder)
    {
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    public User register(RegisterRequest registerRequest){

// 1. Check username
        if(userRepository.existsByUsername(registerRequest.getUsername())){
            throw new RuntimeException("Username already exists");
        }
// 2. Check email
        if(userRepository.existsByEmail(registerRequest.getEmail())){
            throw new RuntimeException("Email already exists");
        }
// 3. Create User entity
        User user=new User();
        user.setUsername(registerRequest.getUsername());
// Never save plain password
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        user.setEmail(registerRequest.getEmail());
        if(registerRequest.getRole().isBlank() || registerRequest.getRole().equals(null)){
            user.setRole("ROLE_USER");
        }else{
             user.setRole(registerRequest.getRole());
        }

        return userRepository.save(user) ;
    }

}
