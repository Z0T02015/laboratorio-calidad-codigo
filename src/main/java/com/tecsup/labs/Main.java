package com.tecsup.labs;

/**
 * Clase principal de ejecución.
 */
public final class Main {

    /**
     * Constructor privado para evitar instanciación.
     */
    private Main() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Método principal.
     * 
     * @param args argumentos de entrada
     */
    public static void main(final String[] args) {

        UserRegistrationService service = new UserRegistrationService();

        System.out.println(
                "Registro: " + 
                service.registerUser("cristhian", "123456", "cris@mail.com")
        );

        System.out.println(
                "Último error: " + 
                service.getLastErrorMessage()
        );
    }
}