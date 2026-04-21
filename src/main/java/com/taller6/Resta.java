package com.taller6;

public class Resta implements OperacionBinaria {
    @Override
    public String getNombre() {
        return "Resta";
    }

    @Override
    public double ejecutar(int a, int b) {
        return a - b;
    }
}
