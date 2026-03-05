# Java ♨️

![Header](./imgs/Header.png)

## Instalar JDK de Java (JDK 25) 📦

### 1. Ingresar a la pagina oficial de Oracle y buscar ***JDK 25***. [Click Aquí para instalar](https://www.oracle.com/java/technologies/downloads/#jdk25-windows)

![image-20260304165053157](./imgs/image-20260304165053157.png)

### 2. Hacer click en el ejecutable

![image-20260304165146152](./imgs/image-20260304165146152.png)

Dar click en *Next* y dejar la ruta de instalación por defecto. Una vez hecho eso, dar click en *Next* y se terminara la instalación.

![image-20260304165650168](./imgs/Snipaste_2026-03-04_16-56-33.png)

---

## Correr archivos Java en VSC 👨‍💻

Una vez instalado el JDK en la computadora es necesario verificar tanto la versión instalada como el compilador, para ello es necesario ingresar el siguiente comando en consola.

```powershell
# Verificacion de la versión de java y java compiler
java -version
javac -version

<#
-- Para 'java -version' la salida debe ser:
java version "25.0.2" 2026-01-20 LTS
Java(TM) SE Runtime Environment (build 25.0.2+10-LTS-69)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.2+10-LTS-69, mixed mode, sharing)

-- Para 'javac -version' la salida debe ser:
javac 25.0.2
#>
```

Ya que se verifico que se tiene instalado correctamente java es hora de abrir VSC y buscar ***Extension Pack for Java***, el cual tener instalado en VSC los siguientes paquetes:

![VSC-Extension](./imgs/Snipaste_2026-03-04_18-35-49.png)

- [📦 Language Support for Java™ by Red Hat](https://marketplace.visualstudio.com/items?itemName=redhat.java)
  - Code Navigation
  - Auto Completion
  - Refactoring
  - Code Snippets
- [📦 Debugger for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-debug)
  - Debugging
- [📦 Test Runner for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-test)
  - Run & Debug JUnit/TestNG Test Cases
- [📦 Maven for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-maven)
  - Project Scaffolding
  - Custom Goals
- [📦 Gradle for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-gradle)
  - View Gradle tasks and project dependencies
  - Gradle file authoring
  - Import Gradle projects via [Gradle Build Server](https://github.com/microsoft/build-server-for-gradle)
- [📦 Project Manager for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-dependency)
  - Manage Java projects, referenced libraries, resource files, packages, classes, and class members

Y listo, ya se tiene todo lo necesario para poder comenzar a programar con Java.

---

## ÍNDICE ☰

### Java Core I — Fundamentos Formales 🟢

#### MÓDULO 1 — Estructura del Lenguaje y Modelo de Ejecución

- Compilación y ejecución
  - JDK vs JRE
  - `javac` → bytecode
  - JVM → ejecución
  - ClassLoader
  - Arquitectura WORA (Write Once, Run Anywhere)

- Estructura de un programa Java

#### MÓDULO 2 — Sistema de Tipos

- Tipos Primitivos

- Tipos de referencia
- Wrappers y Autoboxing

#### MÓDULO 3 — Operadores y Expresiones

#### MÓDULO 4 — Control de Flujo

- Condicionales

- Iteración

#### MÓDULO 5 — Estructuras de Datos Básicas

- Arrays
- Conceptos de complejidad

#### MÓDULO 6 — Métodos y Modelo de Llamada

- Arrays
- Conceptos de complejidad

#### MÓDULO 7 — Programación Orientada a Objetos (POO)

- Clase como unidad de abstracción
- Encapsulamiento
- Inmutabilidad
- Herencia
- Polimorfismo
- Interfaces

#### MÓDULO 8 — Memoria y JVM

#### MÓDULO 9 — Manejo de Errores

#### MÓDULO 10 — Diseño Básico y Buenas Prácticas
