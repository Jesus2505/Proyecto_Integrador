package com.acueductos.model;

public class SolicitudMantenimiento {
    private int id;
    private TipoSolicitud tipo;
    private String componente; // "bomba", "turbina"
    private String codigoSerie;

    public SolicitudMantenimiento(TipoSolicitud tipo, String componente, String codigoSerie) {
        this.tipo = tipo;
        this.componente = componente;
        this.codigoSerie = codigoSerie;
        validate();
    }

    public void validate() {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de solicitud no puede ser nulo");
        }
        if (componente == null || componente.trim().isEmpty()) {
            throw new IllegalArgumentException("Componente no puede ser vacío");
        }
        if (codigoSerie == null || codigoSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("Código de serie no puede ser vacío");
        }
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public TipoSolicitud getTipo() { return tipo; }
    public void setTipo(TipoSolicitud tipo) { this.tipo = tipo; }
    public String getComponente() { return componente; }
    public void setComponente(String componente) { this.componente = componente; }
    public String getCodigoSerie() { return codigoSerie; }
    public void setCodigoSerie(String codigoSerie) { this.codigoSerie = codigoSerie; }
    public String getDescripcion() { return componente + " - " + codigoSerie; }

    @Override
    public String toString() {
        return "SolicitudMantenimiento{" +
                "id=" + id +
                ", tipo=" + tipo +
                ", componente='" + componente + '\'' +
                ", codigoSerie='" + codigoSerie + '\'' +
                '}';
    }
}
