package com.taller6;

public class Division implements OperacionBinaria {
    @Override
    public String getNombre() {
        return "División";
    }

    @Override
    public boolean validar(int a, int b) {
        return b != 0; // Precondición: el divisor no puede ser cero
    }

    @Override
    public double ejecutar(int a, int b) {
        return (double) a / b;
    }
}
