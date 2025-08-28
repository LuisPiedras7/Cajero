package org.example;

public class Denominacion {
    private double valor;
    private int cantidad;

    public Denominacion(double valor, int cantidad) {
        this.valor = valor;
        this.cantidad = cantidad;
    }

    public double getValor() {
        return valor;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void restarCantidad(int cantidadRetirada) {
        this.cantidad -= cantidadRetirada;
    }

    public double getTotal() {
        return valor * cantidad;
    }

    public boolean esBillete() {
        return valor >= 20;
    }

    public String getTipo() {
        return esBillete() ? "Billete" : "Moneda";
    }
}

