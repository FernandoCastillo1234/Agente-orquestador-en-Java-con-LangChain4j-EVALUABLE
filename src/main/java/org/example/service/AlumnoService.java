package org.example.service;

import org.example.model.Alumno;
import org.example.model.Nota;
import org.example.repository.AlumnoRepository;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.function.Supplier;

public class AlumnoService {

    private final SessionFactory sessionFactory;
    private final AlumnoRepository alumnoRepository;

    public AlumnoService(SessionFactory sessionFactory, AlumnoRepository alumnoRepository) {
        this.sessionFactory = sessionFactory;
        this.alumnoRepository = alumnoRepository;
    }

    public Alumno guardar(Alumno alumno) {
        if (alumno == null) throw new NullPointerException("El alumno no puede ser nulo");
        if (alumno.getNombre() == null || alumno.getNombre().isBlank())
            throw new IllegalArgumentException("El nombre es obligatorio");
        alumno.setNombre(alumno.getNombre().trim());
        return enTransaccion(() -> alumnoRepository.guardar(alumno));
    }

    public List<Alumno> listarTodos() {
        return enTransaccion(alumnoRepository::listarTodos);
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        if (nombre == null) throw new NullPointerException("El nombre no puede ser nulo");
        if (nombre.isBlank()) throw new IllegalArgumentException("El nombre no puede estar vacío");
        return enTransaccion(() -> alumnoRepository.buscarPorNombre(nombre.trim()));
    }

    public void cargarDatosPrueba() {
        if (!listarTodos().isEmpty()) return;
        guardar(crearAlumno("Ana", "1DAM", new Nota("Programación", 8.5), new Nota("Bases de datos", 7.0), new Nota("Sistemas", 9.0)));
        guardar(crearAlumno("Luis", "1DAM", new Nota("Programación", 5.5), new Nota("Bases de datos", 6.25)));
        guardar(crearAlumno("Marta", "2DAM", new Nota("Acceso a datos", 9.5), new Nota("Interfaces", 8.0), new Nota("Empresa", 7.5)));
        guardar(crearAlumno("Carlos", "2DAM", new Nota("Acceso a datos", 4.0), new Nota("Interfaces", 6.0)));
    }

    private Alumno crearAlumno(String nombre, String curso, Nota... notas) {
        var alumno = new Alumno();
        alumno.setNombre(nombre);
        alumno.setCurso(curso);
        for (Nota nota : notas) {
            alumno.addNota(nota);
        }
        return alumno;
    }

    private <T> T enTransaccion(Supplier<T> accion) {
        Transaction tx = sessionFactory.getCurrentSession().beginTransaction();
        try {
            T resultado = accion.get();
            tx.commit();
            return resultado;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public static String formatear(Alumno alumno) {
        var sb = new StringBuilder();
        sb.append("%s (%s)%n".formatted(alumno.getNombre(), alumno.getCurso()));
        alumno.getNotas().forEach(n -> sb.append("   - %s: %.2f%n".formatted(n.getAsignatura(), n.getValor())));
        return sb.toString();
    }
}
