package com.taller6;

public interface OperacionUnaria extends Operacion {
    @Override
    default int getCantidadParametros() {
        return 1;
    }

    @Override
    default boolean validarParametros(int[] parametros) {
        if (parametros == null || parametros.length < 1) return false;
        return validar(parametros[0]);
    }

    // Por defecto, cualquier número es válido
    default boolean validar(int a) {
        return true;
    }

    @Override
    default double ejecutar(int[] parametros) {
        return ejecutar(parametros[0]);
    }

    double ejecutar(int a);
}
