package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cajero cajero = new Cajero();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== Cajero Automático =====");
            System.out.println("1. Mostrar saldo del cajero");
            System.out.println("2. Retirar efectivo");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    cajero.mostrarSaldo();
                    break;
                case 2:
                    System.out.print("Ingrese el monto a retirar: ");
                    double monto = scanner.nextDouble();
                    cajero.retirar(monto);
                    break;
                case 3:
                    System.out.println("Saliendo del sistema. ¡Gracias!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 3);

        scanner.close();
    }
}
