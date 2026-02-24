package com.acueductos.model;

public class CisternasS extends Deposito {
    private String forma; // e.g., "cilíndrica"

    public CisternasS(String codigoSerie, double capacidad, Estado estado, TipoAbasto tipoAbasto, String forma) {
        super(codigoSerie, capacidad, estado, tipoAbasto);
        this.forma = forma;
    }

    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }

    @Override
    public String getTipoDeposito() { return "cisterna_simple"; }

    @Override
    public int getCompartimentos() { return 1; }

    @Override
    public String toString() {
        return "CisternasS{" + super.toString() + ", forma='" + forma + "'}";
    }
}
