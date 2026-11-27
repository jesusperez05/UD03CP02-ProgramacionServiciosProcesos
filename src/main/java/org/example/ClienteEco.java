package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteEco {

    static void main() throws IOException {
        try (Socket socket = new Socket("localhost", 5000);
             Scanner teclado = new Scanner(System.in);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Conectado al juego 'Adivina el número'.");
            System.out.println("He pensado un número entre 1 y 100. Adivínalo.");

            boolean acertado = false;
            while (!acertado) {
                int intento = teclado.nextInt();
                salida.println(intento);

                String respuesta = entrada.readLine();
                System.out.println(respuesta);

                if (respuesta.startsWith("CORRECTO")) {
                    System.out.println("¡Enhorabuena!");
                    acertado = true;
                }
            }
        }
    }
}
