package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorEco {

    static void main() throws IOException {
        try (ServerSocket servidor = new ServerSocket(5002)) {
            System.out.println("Servidor 'Adivina el número' en el puerto 5002");

            while (true) {
                Socket cliente = servidor.accept();
                atenderCliente(cliente);
            }
        }
    }

    private static void atenderCliente(Socket cliente) throws IOException {
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        System.out.println("Nuevo cliente. Número secreto: " + numeroSecreto);

        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {

            int intentos = 0;
            boolean acertado = false;
            String linea;
            while (!acertado && (linea = entrada.readLine()) != null) {
                intentos++;
                int intento = Integer.parseInt(linea);

                if (intento < numeroSecreto) {
                    salida.println("MAYOR");
                } else if (intento > numeroSecreto) {
                    salida.println("MENOR");
                } else {
                    salida.println("CORRECTO " + intentos);
                    System.out.println("Cliente acertó en " + intentos + " intentos.");
                    acertado = true;
                }
            }
        }
        cliente.close();
    }
}
