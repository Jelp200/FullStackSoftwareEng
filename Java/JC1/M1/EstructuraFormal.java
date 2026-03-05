/**
 * Programa que permite visualizar la estructura
 * formal de un componente en Java
 * @version 1.0 04-03-2026
 * @author Jorge Peña
 */

// 1. Declaración de paquete (Organización lógica)
// package com.gradustec.modulo1;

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
