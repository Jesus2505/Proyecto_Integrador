package com.acueductos.model;

public abstract class Deposito {
    protected int id;
    protected String codigoSerie;
    protected double capacidad;
    protected Estado estado;
    protected TipoAbasto tipoAbasto;

    public Deposito(String codigoSerie, double capacidad, Estado estado, TipoAbasto tipoAbasto) {
        this.codigoSerie = codigoSerie;
        this.capacidad = capacidad;
        this.estado = estado;
        this.tipoAbasto = tipoAbasto;
        validate();
    }

    public void validate() {
        if (codigoSerie == null || codigoSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("Código de serie no puede ser vacío");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser mayor que cero");
        }
        if (estado == null) {
            throw new IllegalArgumentException("Estado no puede ser nulo");
        }
        if (tipoAbasto == null) {
            throw new IllegalArgumentException("Tipo de abasto no puede ser nulo");
        }
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodigoSerie() { return codigoSerie; }
    public void setCodigoSerie(String codigoSerie) { this.codigoSerie = codigoSerie; }
    public double getCapacidad() { return capacidad; }
    public void setCapacidad(double capacidad) { this.capacidad = capacidad; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
    public TipoAbasto getTipoAbasto() { return tipoAbasto; }
    public void setTipoAbasto(TipoAbasto tipoAbasto) { this.tipoAbasto = tipoAbasto; }

    public abstract String getTipoDeposito();
    public abstract String getForma();
    public abstract int getCompartimentos();

    @Override
    public String toString() {
        return "Deposito{" +
                "id=" + id +
                ", codigoSerie='" + codigoSerie + '\'' +
                ", capacidad=" + capacidad +
                ", estado=" + estado +
                ", tipoAbasto=" + tipoAbasto +
                '}';
    }
}
