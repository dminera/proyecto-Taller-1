package com.danielminera.system.repository;

import com.danielminera.system.model.Users;

public interface AuthenticationInterface {

    Users login(String email, String password);
}
