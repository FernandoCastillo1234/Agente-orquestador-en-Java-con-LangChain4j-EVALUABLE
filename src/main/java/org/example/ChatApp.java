package org.example;

import org.example.ia.ModelProviderOllama;

import java.util.Scanner;

public class ChatApp {

    static void main() {
        var chatModel = new ModelProviderOllama().getChatModel();
        var scanner = new Scanner(System.in);

        System.out.println("Chat iniciado. Escribe 'salir' para terminar.");
        while (true) {
            System.out.print("Tú: ");
            var mensaje = scanner.nextLine().trim();
            if (mensaje.equalsIgnoreCase("salir")) break;
            if (mensaje.isBlank()) continue;
            try {
                System.out.println("IA: " + chatModel.chat(mensaje));
            } catch (RuntimeException e) {
                System.out.println("Error al contactar con el modelo: " + e.getMessage());
            }
        }
        System.out.println("Hasta luego");
    }
}
