package org.example;

import org.example.repository.AlumnoRepository;
import org.example.service.AlumnoService;

public class Main {

    static void main() {
        var sf = SessionFactoryProvider.getSessionFactory();
        var alumnoService = new AlumnoService(sf, new AlumnoRepository(sf));

        alumnoService.cargarDatosPrueba();

        System.out.println("TODOS LOS ALUMNOS");
        System.out.println("-".repeat(80));
        alumnoService.listarTodos().stream().map(AlumnoService::formatear).forEach(System.out::print);

        System.out.println("-".repeat(80));
        System.out.println("BÚSQUEDA POR NOMBRE: ana");
        System.out.println("-".repeat(80));
        alumnoService.buscarPorNombre("ana").stream().map(AlumnoService::formatear).forEach(System.out::print);

        sf.close();
    }
}
