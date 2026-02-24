package com.acueductos.model;

public enum Estado {
    OPERATIVO,
    MANTENIMIENTO,
    FUERA_DE_SERVICIO;

    /**
     * Convierte un String de la base de datos a un valor del Enum de forma segura.
     * Maneja minúsculas, espacios y valores nulos.
     */
    public static Estado fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            return OPERATIVO; // Valor por defecto
        }
        try {
            // Convierte "operativo" -> "OPERATIVO" para que coincida con el Enum
            return Estado.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            System.err.println("Advertencia: Estado desconocido '" + value + "'. Usando OPERATIVO.");
            return OPERATIVO;
        }
    }
}