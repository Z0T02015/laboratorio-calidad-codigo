package com.tecsup.labs;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para registrar usuarios.
 */
public class UserRegistrationService {

    /**
     * Lista de usuarios registrados.
     */
    private final List<String> users = new ArrayList<>();

    /**
     * Último mensaje de error.
     */
    private String lastErrorMessage = "";

    /**
     * Obtiene el último mensaje de error.
     * 
     * @return mensaje de error
     */
    public String getLastErrorMessage() {
        return this.lastErrorMessage;
    }

    /**
     * Registra un nuevo usuario.
     * 
     * @param username nombre de usuario
     * @param password contraseña
     * @param email    correo electrónico
     * @return true si registró correctamente; false si hubo error
     */
    public boolean registerUser(
            final String username,
            final String password,
            final String email) {

        if (username == null || username.isEmpty()) {
            this.lastErrorMessage = "Usuario inválido";
            return false;
        }

        if (password == null || password.length() < 4) {
            this.lastErrorMessage = "Contraseña muy corta";
            return false;
        }

        if (email == null || !email.contains("@")) {
            this.lastErrorMessage = "Correo inválido";
            return false;
        }

        users.add(username);
        this.lastErrorMessage = "";
        return true;
    }
}