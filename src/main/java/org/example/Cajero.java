package org.example;

import java.util.*;

public class Cajero {
    private List<Denominacion> denominaciones;

    public Cajero() {
        this.denominaciones = new ArrayList<>();
        inicializarDenominaciones();
    }

    private void inicializarDenominaciones() {
        denominaciones.add(new Denominacion(1000, 2));
        denominaciones.add(new Denominacion(500, 5));
        denominaciones.add(new Denominacion(200, 10));
        denominaciones.add(new Denominacion(100, 20));
        denominaciones.add(new Denominacion(50, 30));
        denominaciones.add(new Denominacion(20, 40));
        denominaciones.add(new Denominacion(10, 50));
        denominaciones.add(new Denominacion(5, 100));
        denominaciones.add(new Denominacion(2, 200));
        denominaciones.add(new Denominacion(1, 300));
        denominaciones.add(new Denominacion(0.5, 100));

        denominaciones.sort((a, b) -> Double.compare(b.getValor(), a.getValor()));
    }

    public void mostrarSaldo() {
        System.out.println("\n--- Saldo del Cajero ---");
        double total = 0;
        for (Denominacion d : denominaciones) {
            double subtotal = d.getTotal();
            total += subtotal;
            System.out.printf("%s de $%.2f x %d = $%.2f\n",
                    d.getTipo(), d.getValor(), d.getCantidad(), subtotal);
        }
        System.out.printf("** Total disponible: $%.2f **\n", total);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return;
        }

        Map<Double, Integer> retiro = new LinkedHashMap<>();
        double restante = monto;

        for (Denominacion d : denominaciones) {
            int disponibles = d.getCantidad();
            int aEntregar = (int) Math.min(restante / d.getValor(), disponibles);

            if (aEntregar > 0) {
                retiro.put(d.getValor(), aEntregar);
                restante -= aEntregar * d.getValor();
                restante = Math.round(restante * 100.0) / 100.0;
            }
        }

        if (restante > 0.0) {
            System.out.println("No se puede realizar el retiro con las denominaciones disponibles.");
        } else {
            System.out.println(">> Retiro exitoso. Se entregan:");
            for (Map.Entry<Double, Integer> entry : retiro.entrySet()) {
                double valor = entry.getKey();
                int cantidad = entry.getValue();

                System.out.printf("%s de $%.2f x %d\n",
                        (valor >= 20 ? "Billete" : "Moneda"), valor, cantidad);

                for (Denominacion d : denominaciones) {
                    if (d.getValor() == valor) {
                        d.restarCantidad(cantidad);
                        break;
                    }
                }
            }
        }
    }
}

