package Actividades03;

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Random;

public class Ejercicio02x06 {

    static class Cliente {
        double llegada;

        Cliente(double llegada) {
            this.llegada = llegada;
        }
    }

    public static void main(String[] args) {

        Random random = new Random();

        Queue<Cliente> fila = new LinkedList<>();

        // Tiempo en que cada caja terminara su atencion.
        double[] fin = new double[4];

        // Estado de las cajas.
        boolean[] ocupada = new boolean[4];

        double tiempo = 0;
        double proximaLlegada = random.nextDouble() * 2;

        double sumaFila = 0;
        int filaMaxima = 0;
        int atendidos = 0;

        double esperaMaxima = 0;

        boolean caja4Abierta = false;
        double inicioCaja4 = 0;
        double tiempoCaja4 = 0;

        // Simulacion de 7 horas = 420 minutos.
        while (tiempo < 420) {

            // Buscar el siguiente evento.
            double siguiente = proximaLlegada;

            for (int i = 0; i < 4; i++) {
                if (ocupada[i] && fin[i] < siguiente) {
                    siguiente = fin[i];
                }
            }

            if (siguiente > 420) {
                sumaFila += fila.size() * (420 - tiempo);
                tiempo = 420;
                break;
            }

            // Calcular el tiempo promedio de la fila.
            sumaFila += fila.size() * (siguiente - tiempo);

            tiempo = siguiente;

            // Procesar cajas que terminaron.
            for (int i = 0; i < 4; i++) {

                if (ocupada[i] && fin[i] <= tiempo) {
                    ocupada[i] = false;
                    atendidos++;
                }
            }

            // Registrar llegada de un cliente.
            if (tiempo >= proximaLlegada
                    && proximaLlegada < 420) {

                fila.add(new Cliente(tiempo));

                proximaLlegada =
                        tiempo + random.nextDouble() * 2;
            }

            // Registrar el maximo de personas en espera.
            filaMaxima = Math.max(filaMaxima, fila.size());

            // Abrir la cuarta caja si hay mas de 20 esperando.
            if (!caja4Abierta && fila.size() > 20) {

                caja4Abierta = true;
                inicioCaja4 = tiempo;

                System.out.println(
                    "Caja 4 abierta en el minuto: "
                    + tiempo);
            }

            // Asignar clientes a cajas disponibles.
            while (!fila.isEmpty()) {

                int[] disponibles = new int[4];
                int cantidad = 0;

                for (int i = 0; i < 3; i++) {
                    if (!ocupada[i]) {
                        disponibles[cantidad++] = i;
                    }
                }

                if (caja4Abierta && !ocupada[3]) {
                    disponibles[cantidad++] = 3;
                }

                if (cantidad == 0) {
                    break;
                }

                // Elegir aleatoriamente una caja libre.
                int posicion = random.nextInt(cantidad);
                int caja = disponibles[posicion];

                Cliente cliente = fila.remove();

                double espera = tiempo - cliente.llegada;

                esperaMaxima = Math.max(
                        esperaMaxima, espera);

                // Tiempo de atencion de cada caja.
                double servicio;

                if (caja == 0) {
                    servicio = 1.5 + random.nextDouble();
                } else if (caja == 1) {
                    servicio = 2 + random.nextDouble() * 3;
                } else if (caja == 2) {
                    servicio = 2 + random.nextDouble() * 2;
                } else {
                    servicio = 2 + random.nextDouble() * 2.5;
                }

                fin[caja] = tiempo + servicio;
                ocupada[caja] = true;
            }

            // Cerrar caja 4 cuando no hay clientes esperando
            // y la caja 4 ya termino su atencion.
            if (caja4Abierta
                    && fila.isEmpty()
                    && !ocupada[3]) {

                caja4Abierta = false;

                tiempoCaja4 += tiempo - inicioCaja4;

                System.out.println(
                    "Caja 4 cerrada en el minuto: "
                    + tiempo);
            }
        }

        // Si la cuarta caja sigue abierta al finalizar.
        if (caja4Abierta) {
            tiempoCaja4 += 420 - inicioCaja4;
        }

        // Resultados finales.
        double promedioFila = sumaFila / 420;

        System.out.println("\n===== RESULTADOS =====");

        System.out.println(
            "Clientes atendidos: " + atendidos);

        System.out.printf(
            "Tamano promedio de la fila: %.2f personas%n",
            promedioFila);

        System.out.println(
            "Tamano maximo de la fila: " + filaMaxima);

        System.out.printf(
            "Tiempo maximo de espera: %.2f minutos%n",
            esperaMaxima);

        System.out.printf(
            "Tiempo abierta la caja 4: %.2f minutos%n",
            tiempoCaja4);

        System.out.println(
            "Clientes que quedaron esperando: " + fila.size());
    }
}

