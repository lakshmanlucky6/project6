package com.trainbooking.service;

import com.trainbooking.entity.User;
import com.trainbooking.exception.ResourceNotFoundException;
import com.trainbooking.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
    
    public Long getUserIdByUsername(String username) {
        return getUserByUsername(username).getUserId();
    }
}
