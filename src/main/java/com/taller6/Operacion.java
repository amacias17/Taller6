package com.taller6;

/**
 * Principio de Segregación de Interfaces (ISP):
 * En lugar de tener una única interfaz "gorda" con muchos métodos, 
 * Operacion ahora es simplemente la composición de interfaces más pequeñas 
 * y con propósitos específicos.
 */
public interface Operacion extends Descriptible, Ejecutable, Validable {
}
