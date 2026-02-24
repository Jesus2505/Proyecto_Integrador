package com.acueductos.model;

public class Tanque extends Deposito {
    private String material; // e.g., "acero"

    public Tanque(String codigoSerie, double capacidad, Estado estado, TipoAbasto tipoAbasto, String material) {
        super(codigoSerie, capacidad, estado, tipoAbasto);
        this.material = material;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    @Override
    public String getTipoDeposito() { return "tanque"; }

    @Override
    public String getForma() { return ""; }

    @Override
    public int getCompartimentos() { return 1; }

    @Override
    public String toString() {
        return "Tanque{" + super.toString() + ", material='" + material + "'}";
    }
}
