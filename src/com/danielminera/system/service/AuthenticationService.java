package com.danielminera.system.service;

import com.danielminera.system.model.Users;
import com.danielminera.system.repository.AuthenticationRepository;
import com.danielminera.system.repository.AuthenticationStatus;

public class AuthenticationService {

    private final AuthenticationRepository authenticationRepository;
    private final UserService userService;

    public AuthenticationService() {
        this.authenticationRepository = new AuthenticationRepository();
        this.userService = new UserService();
    }

    public AuthenticationStatus authenticate(String email, String password) {

        // Primero verificar si existe el usuario
        Users user = userService.findUserByEmail(email);

        if (user == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }

        // Si existe, validar correo y contraseña
        Users authenticatedUser =
                authenticationRepository.login(email, password);

        if (authenticatedUser != null) {
            return AuthenticationStatus.LOGIN_SUCCESS;
        }

        return AuthenticationStatus.NOT_EXIST_USER;
    }
}