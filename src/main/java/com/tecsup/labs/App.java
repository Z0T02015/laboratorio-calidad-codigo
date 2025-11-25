package com.tecsup.labs;

/**
 * Clase principal de utilidad.
 */
public final class App {

    /**
     * Constructor privado para evitar instanciación.
     */
    private App() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Método principal.
     * 
     * @param args argumentos de entrada
     */
    public static void main(final String[] args) {
        System.out.println("Hola mundo desde App");
    }
}