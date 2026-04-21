package com.taller6;

public interface OperacionBinaria extends Operacion {
    @Override
    default int getCantidadParametros() {
        return 2;
    }

    @Override
    default boolean validarParametros(int[] parametros) {
        if (parametros == null || parametros.length < 2) return false;
        return validar(parametros[0], parametros[1]);
    }

    // Por defecto, cualquier par de números es válido para operaciones básicas
    default boolean validar(int a, int b) {
        return true;
    }

    @Override
    default double ejecutar(int[] parametros) {
        return ejecutar(parametros[0], parametros[1]);
    }

    double ejecutar(int a, int b);
}
