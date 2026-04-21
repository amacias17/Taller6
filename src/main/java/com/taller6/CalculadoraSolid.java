package com.taller6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalculadoraSolid {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        List<Operacion> operaciones = new ArrayList<>();
        operaciones.add(new Suma());
        operaciones.add(new Resta());
        operaciones.add(new Multiplicacion());
        operaciones.add(new Division());
        operaciones.add(new RaizCuadrada());
        operaciones.add(new LogaritmoNatural());

        System.out.println("=== Calculadora SOLID ===");

        while (continuar) {
            // Utilizamos un método que solo depende de la interfaz "Descriptible"
            mostrarMenu(operaciones);

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }

            int opcionSalir = operaciones.size() + 1;
            if (opcion == opcionSalir) {
                continuar = false;
                System.out.println("Saliendo de la calculadora...");
                continue;
            }

            if (opcion < 1 || opcion > operaciones.size()) {
                System.out.println("Opción no válida. Por favor seleccione una opción del 1 al " + opcionSalir + ".");
                continue;
            }

            try {
                Operacion operacionSeleccionada = operaciones.get(opcion - 1);
                int cantidadParametros = operacionSeleccionada.getCantidadParametros();
                int[] parametros = new int[cantidadParametros];

                for (int i = 0; i < cantidadParametros; i++) {
                    System.out.print("Ingrese el parámetro " + (i + 1) + " (entero): ");
                    parametros[i] = Integer.parseInt(scanner.nextLine());
                }

                // Delegamos la ejecución y validación al contrato completo "Operacion"
                if (!operacionSeleccionada.validarParametros(parametros)) {
                    System.out.println("Error Matemático: Los parámetros ingresados rompen las reglas de la operación '" + operacionSeleccionada.getNombre() + "'.");
                    continue;
                }

                double resultado = operacionSeleccionada.ejecutar(parametros);
                System.out.println("Resultado de " + operacionSeleccionada.getNombre() + ": " + resultado);

            } catch (NumberFormatException e) {
                System.out.println("Error: Formato de número inválido. Debe ingresar un número entero.");
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }

        scanner.close();
    }

    /**
     * Principio de Segregación de Interfaces (ISP) en acción:
     * Este método se encarga exclusivamente de mostrar el menú interactivo.
     * Al requerir una lista de "Descriptible", garantizamos que no puede llamar 
     * por error a métodos como ejecutar() o validarParametros(), ya que no los necesita.
     * Solo depende de lo que realmente usa (getNombre()).
     */
    private static void mostrarMenu(List<? extends Descriptible> descriptibles) {
        System.out.println("\nSeleccione una operación:");
        for (int i = 0; i < descriptibles.size(); i++) {
            System.out.println((i + 1) + ". " + descriptibles.get(i).getNombre());
        }
        System.out.println((descriptibles.size() + 1) + ". Salir");
        System.out.print("Opción: ");
    }
}
