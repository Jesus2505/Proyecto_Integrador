package com.acueductos.model;

public enum Eficiencia {
    E85, E90, E95;

    public static Eficiencia fromString(String value) {
        if (value == null || value.trim().isEmpty()) return E85;

        // Si la DB manda "85.0" o "85", nos quedamos solo con la parte entera
        String clean = value.split("\\.")[0].replace("E", "").trim();

        // Mapeamos el número a la constante del Enum
        switch (clean) {
            case "85": return E85;
            case "90": return E90;
            case "95": return E95;
            default: return E85;
        }
    }
}