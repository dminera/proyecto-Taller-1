package com.danielminera.system.repository;

import com.danielminera.system.model.Users;

public interface UserInterface {

    boolean createUser(Users user);

    Users findUserByEmail(String email);
}