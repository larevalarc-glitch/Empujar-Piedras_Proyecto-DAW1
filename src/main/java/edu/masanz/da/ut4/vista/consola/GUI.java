package edu.masanz.da.ut4.vista.consola;

import java.sql.SQLOutput;
import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("""
                W. Mover arriba
                A. Mover izquierda
                S. Mover abajo
                D. Mover derecha
                0. Salir
                """);
    }

    public static void mostrarCasilla(String simbolo) {

    }

    public static void nuevaLinea() {
        System.out.println("");
    }

    public static void mostrarMensaje(String mensaje) {
    }

    public static String pedirAccion() {
        Scanner teclado = new Scanner(System.in);
        try {
            System.out.print("Introduce una acción: ");
            String accion = teclado.nextLine();
            return accion.toUpperCase();
        } catch (Exception e) {
            return "0";
        }

    }
}
