package com.acueductos.model;

public class Bomba {
    private int id;
    private String codigoSerie;
    private Estado estado;
    private TipoFuncionamiento tipoFuncionamiento;
    private double potenciaHP;

    public Bomba() {}

    public Bomba(String codigoSerie, Estado estado, TipoFuncionamiento tipoFuncionamiento, double potenciaHP) {
        this.codigoSerie = codigoSerie;
        this.estado = estado;
        this.tipoFuncionamiento = tipoFuncionamiento;
        this.potenciaHP = potenciaHP;
        validate();
    }

    public void validate() {
        if (codigoSerie == null || codigoSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("Código de serie no puede ser vacío");
        }
        if (estado == null) {
            throw new IllegalArgumentException("Estado no puede ser nulo");
        }
        if (tipoFuncionamiento == null) {
            throw new IllegalArgumentException("Tipo de funcionamiento no puede ser nulo");
        }
        if (potenciaHP <= 0) {
            throw new IllegalArgumentException("Potencia debe ser mayor que cero");
        }
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodigoSerie() { return codigoSerie; }
    public void setCodigoSerie(String codigoSerie) { this.codigoSerie = codigoSerie; }
    public Estado getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = Estado.valueOf(estado); }
    public TipoFuncionamiento getTipoFuncionamiento() { return tipoFuncionamiento; }
    public void setTipoFuncionamiento(TipoFuncionamiento tipoFuncionamiento) { this.tipoFuncionamiento = tipoFuncionamiento; }
    public void setTipoFuncionamiento(String tipoFuncionamiento) { this.tipoFuncionamiento = TipoFuncionamiento.valueOf(tipoFuncionamiento); }
    public double getPotenciaHP() { return potenciaHP; }
    public void setPotenciaHP(double potenciaHP) { this.potenciaHP = potenciaHP; }

    @Override
    public String toString() {
        return "Bomba{" +
                "id=" + id +
                ", codigoSerie='" + codigoSerie + '\'' +
                ", estado=" + estado +
                ", tipoFuncionamiento=" + tipoFuncionamiento +
                ", potenciaHP=" + potenciaHP +
                '}';
    }
}
