package com.acueductos.model;

public enum TipoFuncionamiento {
    CENTRIFUGA, // Asegúrate que esté escrito ASÍ, en mayúsculas
    PERISTALTICA,
    SUMERGIBLE;

    public static TipoFuncionamiento fromString(String value) {
        if (value == null) return CENTRIFUGA;
        try {
            return TipoFuncionamiento.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            return CENTRIFUGA;
        }
    }
}