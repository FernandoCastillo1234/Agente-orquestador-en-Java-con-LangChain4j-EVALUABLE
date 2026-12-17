package org.example;

import org.example.ia.ModelProviderOllama;
import org.example.repository.AlumnoRepository;
import org.example.service.AlumnoService;
import org.example.service.OrquestadorService;

import java.util.Scanner;

public class ChatApp {

    static void main() {
        var chatModel = new ModelProviderOllama().getChatModel();
        var sf = SessionFactoryProvider.getSessionFactory();
        var alumnoService = new AlumnoService(sf, new AlumnoRepository(sf));
        alumnoService.cargarDatosPrueba();
        var orquestador = new OrquestadorService(chatModel, alumnoService);
        var scanner = new Scanner(System.in);

        System.out.println("Chat de alumnos iniciado. Escribe 'salir' para terminar.");
        while (true) {
            System.out.print("Tú: ");
            var mensaje = scanner.nextLine().trim();
            if (mensaje.equalsIgnoreCase("salir")) break;
            if (mensaje.isBlank()) continue;
            try {
                System.out.println("IA:\n" + orquestador.procesar(mensaje));
            } catch (RuntimeException e) {
                System.out.println("Error al procesar el mensaje: " + e.getMessage());
            }
        }
        System.out.println("Hasta luego");
        sf.close();
    }
}
