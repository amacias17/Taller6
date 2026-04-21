package com.taller6;

public class Suma implements OperacionBinaria {
    @Override
    public String getNombre() {
        return "Suma";
    }

    @Override
    public double ejecutar(int a, int b) {
        return a + b;
    }
}
