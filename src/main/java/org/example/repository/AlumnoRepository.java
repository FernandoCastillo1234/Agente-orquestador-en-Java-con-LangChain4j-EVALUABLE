package org.example.repository;

import org.example.model.Alumno;
import org.hibernate.SessionFactory;

import java.util.List;

public class AlumnoRepository {

    private final SessionFactory sessionFactory;

    public AlumnoRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Alumno guardar(Alumno alumno) {
        var session = sessionFactory.getCurrentSession();
        if (alumno.getId() == null) {
            session.persist(alumno);
            return alumno;
        }
        return session.merge(alumno);
    }

    public List<Alumno> listarTodos() {
        return sessionFactory.getCurrentSession()
                .createQuery("select distinct a from Alumno a left join fetch a.notas order by a.id", Alumno.class)
                .getResultList();
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        return sessionFactory.getCurrentSession()
                .createQuery("select distinct a from Alumno a left join fetch a.notas where lower(a.nombre) like lower(:nombre) order by a.id", Alumno.class)
                .setParameter("nombre", "%" + nombre + "%")
                .getResultList();
    }
}
