# Estructura del Lenguaje y Modelo de Ejecución 友

![HM1](./../../imgs/M1/HM1.png)

Al final de este módulo el lector deberá saber y comprender los temas acerca de:

- **Compilación y ejecución**
  - JDK vs JRE
  - Proceso
  - `ClassLoader`
  - Arquitectura WORA (Write Once, Run Anywhere)

- **Estructura de un programa Java**
  - Implementación técnica.


---

## Compilación y ejecución 🏗️

A diferencia de los lenguajes puramente compilados (C++) o interpretados (Python), Java utiliza un modelo hibrido para garantizar portabilidad y rendimiento.

### 🔸 JDK vs JRE

| Java Development Kit                                         | Java Runtime Environment                                     |
| ------------------------------------------------------------ | ------------------------------------------------------------ |
| Es el superconjunto. Contiene las herramientas de desarrollo (compilador `javac`, depuradores, `javadoc`) y el JRE. Es indispensable para **crear** software. | Es el subconjunto necesario para **ejecutar** aplicaciones. Contiene la JVM y las bibliotecas estándar (Java API). |

> **Nota:** En versiones modernas (Java 11+), la distribución del JRE por separado ha sido minimizada en favor de imágenes de ejecución personalizadas con `jlink`.

### 🔸Proceso

1. **Código fuente (`.java`):** Es el texto plano el cual es escrito por el desarrollador.
2. **Compilación (`javac`):** El compilador de Java no genera código máquina específico para un procesador. Genera **Bytecode**, un lenguaje intermedio de bajo nivel almacenado en archivos `.class`.
3. **Ejecución (JVM):** La maquina virtual de Java carga el bytecode, lo verifica y lo traduce a instrucciones de hardware en tiempo de ejecución.

```mermaid
flowchart LR
    A["<b>Código Fuente (.java)</b><br>Texto plano escrito por el desarrollador"]
    B["<b>Compilación (javac)</b><br>Genera Bytecode (.class)"]
    C["<b>Bytecode</b><br>Lenguaje intermedio de bajo nivel"]
    D["<b>Ejecución (JVM)</b><br>Carga, verifica y traduce a código máquina"]
    E["Hardware<br>CPU / Sistema Operativo"]

    A -->|Compilador Java| B
    B --> C
    C -->|Carga y Verificación| D
    D -->|Traducción JIT| E
```

### 🔸`ClassLoader`

Es el componente de la JVM encargado de cargar dinámicamente las clases en memoria. Sigue un modelo de delegación jerárquica:

1. **Bootstrap ClassLoader:** Carga las clases núcleo de Java (`rt.jar`, `java.base`).
2. **Platform/Extension ClassLoader:** Carga bibliotecas de extensiones.
3. **Application ClassLoader:** Carga las clases definidas en el *classpath* del usuario.

### 🔸Arquitectura WORA (Write Once, Run Anywhere)

Esta filosofía se logra gracias a que JVM actúa como una capa de abstracción. El bytecode es universal; lo que cambia es la implementación de la JVM para cada SO (Linux, Windows, macOS).

## Estructura de un programa Java 🏗️

Un programa en Java se organiza en unidades llamadas **clases**. Todo el código debe residir dentro de una.

### 🔸Implementación técnica

A continuación, se presenta la estructura formal de un componente en Java, aplicando las reglas de nomenclatura y organización de paquetes.

```java
/**
 * Programa que permite visualizar la estructura
 * formal de un componente en Java
 * @version 1.0 04-03-2026
 * @author Jorge Peña
 */

// 1. Declaración de paquete (Organización lógica)
package com.gradustec.modulo1;

// 2. Importaciones (Uso de bibliotecas externas o del JDK)
import java.time.LocalDateTime;

/**
 * Clase: Unidad básica de abstracción en Java.
 * El nombre de la clase debe coincidir con el nombre del archivo.
 */
public class EstructuraFormal {

    // 3. Atributos (Estado de la clase)
    private static final String VERSION = "25.0";

    // 4. Método Principal (Punto de entrada/Entry point)
    // Signature: public (acceso global), static (no requiere instancia), 
    // void (no retorna), String[] args (parámetros de consola).
    public static void main(String[] args) {
        
        // Uso de una variable local
        String mensaje = "Iniciando sistema...";
        
        imprimirEstado(mensaje);
    }

    /**
     * Método auxiliar para demostrar la modularidad.
     * @param info mensaje a mostrar
     */
    private static void imprimirEstado(String info) {
        System.out.println("LOG: " + info);
        System.out.println("Timestamp: " + LocalDateTime.now());
        System.out.println("Versión de Java Core: " + VERSION);
    }
}
```

- **Diseño:** Se observa el uso de modificadores de acceso (`public`, `private`) para proteger la integridad de los datos.

- **JVM:** Al ejecutar este código, el `ClassLoader` localizará `EstructuraFormal.class`, la cargará en el área de métodos (*Metaspace*), y el hilo principal buscará la firma exacta del método `main`.

- **Memoria:** El literal `"Iniciando sistema..."` se almacena en el *String Constant Pool* para optimizar el uso de memoria.

| Archivo desarrollado                               | Archivo generado                                     |
| -------------------------------------------------- | ---------------------------------------------------- |
| [`EstructuraFormal.java`](./EstructuraFormal.java) | [`EstructuraFormal.class`](./EstructuraFormal.class) |
