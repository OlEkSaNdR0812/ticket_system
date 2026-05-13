package com.example.ticket_system.service;

import com.example.ticket_system.entity.User;
import com.example.ticket_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getAllUsersWithTickets() {
        return userRepository.findAllUsersWithTickets();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
}