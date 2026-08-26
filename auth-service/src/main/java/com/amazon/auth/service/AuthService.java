package com.amazon.auth.service;

import com.amazon.auth.dto.LoginRequest;
import com.amazon.auth.dto.LoginResponse;
import com.amazon.auth.dto.RegisterRequest;
import com.amazon.auth.entity.User;
import com.amazon.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTService jwtService)
    {
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService = jwtService;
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

    public LoginResponse login(LoginRequest loginRequest)
    {
        User user= userRepository.findByUsername(loginRequest.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));

        boolean passwordMatchs= passwordEncoder.matches(
                                                        loginRequest.getPassword(),
                                                        user.getPassword());
        if(!passwordMatchs){
            throw new RuntimeException("Username and password doesn't match");
        }

        String token= jwtService.generateToken(user.getUsername(),user.getRole());

        LoginResponse loginResponse=new LoginResponse();
        loginResponse.setToken(token);

        return loginResponse;
    }


}
