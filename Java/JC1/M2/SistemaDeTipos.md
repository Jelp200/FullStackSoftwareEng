# Sistema de Tipos ⚙️

![HM1](./../../imgs/M1/HM1.png)

Al final de este módulo el lector deberá saber y comprender los temas acerca de:

- **Tipos primitivos (Rendimiento Directo)**
  
- **Tipos de Referencia: Objetos y Memoria Dinámica**
  
- **Clases Wrapper y Autoboxing**

Este módulo es fundamental, ya que las decisiones sobre qué tipos de datos utilizar impactan directamente en el consumo de memoria, la carga del *Garbage Collector* (GC) y el rendimiento general de la aplicación.


---

## Tipos Primitivos: Rendimiento Directo 🛠️

Los tipos primitivos no son objetos. Representan valores puros y carecen de estado o comportamiento (métodos).

- **Gestión de Memoria (JVM):** Las variables locales de tipo primitivo se asignan directamente en el **Stack** (Pila de ejecución del hilo), lo que garantiza un acceso extremadamente rápido (complejidad espacial $\mathcal{O}(1)$) y su liberación inmediata cuando el método termina, sin involucrar al Garbage Collector.

Java define 8 tipos primitivos estandarizados:

- **Enteros:** `byte` (8 bits), `short` (16 bits), `int` (32 bits), `long` (64 bits).
- **Punto Flotante (IEEE 754):** `float` (32 bits), `double` (64 bits).
- **Caracteres:** `char` (16 bits, representación Unicode UTF-16).
- **Booleanos:** `boolean` (Tamaño dependiente de la JVM, generalmente 1 byte en arrays, operado como `int` internamente).