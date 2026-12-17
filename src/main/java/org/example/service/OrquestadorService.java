package org.example.service;

import dev.langchain4j.model.chat.ChatModel;
import org.example.model.Alumno;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

public class OrquestadorService {

    private static final String AVISO = "Solo puedo atender consultas sobre alumnos y sus notas.";

    private final ChatModel chatModel;
    private final AlumnoService alumnoService;
    private final ObjectMapper mapper = new ObjectMapper();

    public OrquestadorService(ChatModel chatModel, AlumnoService alumnoService) {
        this.chatModel = chatModel;
        this.alumnoService = alumnoService;
    }

    public String procesar(String mensaje) {
        var prompt = """
                Eres un clasificador de intenciones de una aplicación de gestión de alumnos.
                Responde ÚNICAMENTE con un JSON válido, sin texto adicional ni bloques de código.

                Tools disponibles:
                - buscar_alumno: busca un alumno por su nombre. Parámetros: {"nombre": "<nombre>"}
                - listar_alumnos: lista todos los alumnos con sus notas. Parámetros: {}
                - ninguna: el mensaje no tiene relación con alumnos o sus notas. Parámetros: {}

                Ejemplos:
                "dame los datos de Ana" -> {"tool":"buscar_alumno","parametros":{"nombre":"Ana"}}
                "muéstrame todos" -> {"tool":"listar_alumnos","parametros":{}}
                "¿qué tiempo hace hoy?" -> {"tool":"ninguna","parametros":{}}

                Mensaje del usuario: %s
                """.formatted(mensaje);

        var respuesta = chatModel.chat(prompt);
        JsonNode json;
        try {
            json = mapper.readTree(extraerJson(respuesta));
        } catch (RuntimeException e) {
            return AVISO;
        }

        var tool = json.path("tool").asString("");
        var parametros = json.path("parametros");

        return switch (tool) {
            case "buscar_alumno" -> buscarAlumno(parametros.path("nombre").asString(""));
            case "listar_alumnos" -> formatear(alumnoService.listarTodos());
            default -> AVISO;
        };
    }

    private String buscarAlumno(String nombre) {
        if (nombre.isBlank()) return "No he entendido el nombre del alumno que buscas.";
        var alumnos = alumnoService.buscarPorNombre(nombre);
        if (alumnos.isEmpty()) return "No se ha encontrado ningún alumno con el nombre " + nombre + ".";
        return formatear(alumnos);
    }

    private String formatear(List<Alumno> alumnos) {
        if (alumnos.isEmpty()) return "No hay alumnos registrados.";
        return alumnos.stream().map(AlumnoService::formatear).collect(Collectors.joining());
    }

    private String extraerJson(String texto) {
        int inicio = texto.indexOf('{');
        int fin = texto.lastIndexOf('}');
        if (inicio == -1 || fin <= inicio) throw new IllegalArgumentException("La respuesta no contiene JSON");
        return texto.substring(inicio, fin + 1);
    }
}
