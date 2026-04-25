package com.curation.platform.modules.user.service;

import com.curation.platform.modules.user.UserRepository;
import com.curation.platform.modules.user.dto.RegisterRequest;
import com.curation.platform.modules.user.dto.UserResponse;
import com.curation.platform.modules.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterRequest register){

        if (userRepository.existsByEmail(register.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User newUser = new User();
        newUser.setName(register.getName());
        newUser.setEmail(register.getEmail());
        newUser.setPassword(passwordEncoder.encode(register.getPassword()));
        newUser.setRole("STUDENT");

        User savedUser = userRepository.save(newUser);

        return new UserResponse(savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail());
    }
}