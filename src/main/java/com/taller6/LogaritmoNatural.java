package com.taller6;

public class LogaritmoNatural implements OperacionUnaria {
    @Override
    public String getNombre() {
        return "Logaritmo Natural";
    }

    @Override
    public boolean validar(int a) {
        return a > 0; // Precondición: el número debe ser estrictamente positivo
    }

    @Override
    public double ejecutar(int a) {
        return Math.log(a);
    }
}
