package com.taller6;

public class RaizCuadrada implements OperacionUnaria {
    @Override
    public String getNombre() {
        return "Raíz Cuadrada";
    }

    @Override
    public boolean validar(int a) {
        return a >= 0; // Precondición: el número no puede ser negativo
    }

    @Override
    public double ejecutar(int a) {
        return Math.sqrt(a);
    }
}
