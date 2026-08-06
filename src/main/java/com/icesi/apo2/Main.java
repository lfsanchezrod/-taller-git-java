package com.icesi.apo2;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            nombre = "invitado";
        }

        System.out.println("Hola, %s! Bienvenido al proyecto con Git.".formatted(nombre));

        System.out.println("Hasta luego, %s. Gracias por usar el programa.".formatted(nombre));

        sc.close();
    }
}