# Calculadora SOLID

Este proyecto es una calculadora de consola implementada en Java 21, diseñada aplicando los principios SOLID, con un enfoque particular en el **Principio de Responsabilidad Única (SRP)** y el **Principio de Abierto/Cerrado (OCP)**. Cada componente ha sido separado en su propio archivo respetando el principio de responsabilidad única.

## Responsabilidades de los Componentes

La lógica está rigurosamente separada utilizando interfaces y clases, donde cada una vive en su propio archivo (`.java`). A continuación se detallan las responsabilidades de cada componente:

### 1. Abstracciones (Interfaces)
Tienen la responsabilidad de definir los contratos para que el código sea polimórfico y desacoplado.
- **`OperacionBinaria`**: Define el contrato para cualquier operación matemática que requiera exactamente dos parámetros enteros.
- **`OperacionUnaria`**: Define el contrato para cualquier operación matemática que requiera exactamente un parámetro entero.

### 2. Implementaciones (Clases de Operaciones)
Cada una de las siguientes clases tiene una **única responsabilidad**: ejecutar su respectiva operación matemática. Si la forma en que se ejecuta una operación cambia, solo la clase específica se ve afectada.

*   **`Suma`**: Responsable exclusivo de calcular la adición entre dos números.
*   **`Resta`**: Responsable exclusivo de calcular la diferencia entre dos números.
*   **`Multiplicacion`**: Responsable exclusivo de calcular el producto.
*   **`Division`**: Responsable de dividir dos números y manejar su restricción matemática (lanzar un error si el divisor es cero).
*   **`RaizCuadrada`**: Responsable de calcular la raíz cuadrada, validando previamente que el argumento no sea negativo.
*   **`LogaritmoNatural`**: Responsable de calcular el logaritmo natural, validando que el argumento sea un número estrictamente positivo.

### 3. Interfaz de Usuario / Controlador
*   **Método `main(String[] args)`**: Tiene la responsabilidad de actuar como coordinador y manejar la interacción con el usuario. Sus tareas específicas son:
    - Mostrar el menú interactivo en la consola.
    - Leer y validar (formato numérico) las entradas del teclado del usuario mediante `Scanner`.
    - Actuar como una fábrica rudimentaria eligiendo qué operación instanciar según la opción.
    - Capturar excepciones y mostrarlas en formato de texto legible (Errores matemáticos o de entrada).

## Cumplimiento de Principios SOLID

- **SRP (Single Responsibility Principle)**: Se separa la lógica matemática pura en diferentes clases (cada operación en un archivo distinto) de la recolección de datos y presentación en consola (la clase `CalculadoraSolid` y su método `main`).
- **OCP (Open/Closed Principle)**: El diseño está *abierto a la extensión* pero *cerrado a la modificación*. Para añadir una nueva operación (por ejemplo, "Potencia"), se debe crear una nueva clase `class Potencia implements OperacionBinaria` en un nuevo archivo, sin necesidad de modificar el código existente de `Suma`, `Resta`, etc.

## Tecnologías
- **Java 21**: Uso de características modernas como el *Switch Expressions*.
- **Maven**: Para la gestión del ciclo de vida y dependencias.
- **JUnit 5**: Listo en la estructura del proyecto (`pom.xml`) para implementar pruebas sobre las operaciones individuales.
