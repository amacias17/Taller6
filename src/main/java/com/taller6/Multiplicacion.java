package com.taller6;

public class Multiplicacion implements OperacionBinaria {
    @Override
    public String getNombre() {
        return "Multiplicación";
    }

    @Override
    public double ejecutar(int a, int b) {
        return a * b;
    }
}
