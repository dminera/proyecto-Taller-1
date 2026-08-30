package com.danielminera.system.service;

import com.danielminera.system.model.Users;
import com.danielminera.system.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public boolean createUser(Users user) {
        return userRepository.createUser(user);
    }

    public Users findUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }
}
