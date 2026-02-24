package com.acueductos.model;

public class Turbina {
    private int id;
    private String codigoSerie;
    private Estado estado;
    private Eficiencia eficiencia;

    public Turbina() {}

    public Turbina(String codigoSerie, Estado estado, Eficiencia eficiencia) {
        this.codigoSerie = codigoSerie;
        this.estado = estado;
        this.eficiencia = eficiencia;
        validate();
    }

    public void validate() {
        if (codigoSerie == null || codigoSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("Código de serie no puede ser vacío");
        }
        if (estado == null) {
            throw new IllegalArgumentException("Estado no puede ser nulo");
        }
        if (eficiencia == null) {
            throw new IllegalArgumentException("Eficiencia no puede ser nula");
        }
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodigoSerie() { return codigoSerie; }
    public void setCodigoSerie(String codigoSerie) { this.codigoSerie = codigoSerie; }
    public Estado getEstado() { return estado; }

    public void setEstado(String estado) {
        this.estado = Estado.fromString(estado);
    }

    public void setEficiencia(String eficiencia) {
        this.eficiencia = Eficiencia.fromString(eficiencia);
    }

    public void setEstado(Estado estado) { this.estado = estado; }
    public Eficiencia getEficiencia() { return eficiencia; }
    public void setEficiencia(Eficiencia eficiencia) { this.eficiencia = eficiencia; }

    @Override
    public String toString() {
        return "Turbina{" +
                "id=" + id +
                ", codigoSerie='" + codigoSerie + '\'' +
                ", estado=" + estado +
                ", eficiencia=" + eficiencia +
                '}';
    }
}
