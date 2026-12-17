package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "alumno")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "curso")
    private String curso;

    @ToString.Exclude
    @OneToMany(mappedBy = "alumno", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Nota> notas = new ArrayList<>();

    public void addNota(Nota nota) {
        nota.setAlumno(this);
        notas.add(nota);
    }

    public void removeNota(Nota nota) {
        notas.remove(nota);
        nota.setAlumno(null);
    }
}
