package com.acueductos.model;

public class CisternasC extends Deposito {
    private String forma;
    private int numeroCompartimentos;

    public CisternasC(String codigoSerie, double capacidad, Estado estado, TipoAbasto tipoAbasto, String forma, int numeroCompartimentos) {
        super(codigoSerie, capacidad, estado, tipoAbasto);
        this.forma = forma;
        this.numeroCompartimentos = numeroCompartimentos;
    }

    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }
    public int getNumeroCompartimentos() { return numeroCompartimentos; }
    public void setNumeroCompartimentos(int numeroCompartimentos) { this.numeroCompartimentos = numeroCompartimentos; }

    @Override
    public String getTipoDeposito() { return "cisterna_compleja"; }

    @Override
    public int getCompartimentos() { return numeroCompartimentos; }

    @Override
    public String toString() {
        return "CisternasC{" + super.toString() + ", forma='" + forma + "', numeroCompartimentos=" + numeroCompartimentos + "}";
    }
}
