package com.mafumet.login.service;

import org.springframework.stereotype.Service;

@Service
public class PasswordValidator {

    public boolean isValid(String password) {
        // Requisitos mínimos:
        // - al menos 8 caracteres
        // - al menos 1 mayúscula
        // - al menos 1 minúscula
        // - al menos 1 número
        // - al menos 1 símbolo
        return password != null &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$");
    }
}
