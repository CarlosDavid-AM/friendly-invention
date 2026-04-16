package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "especialidades")
public class Especialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idespecialidad")
    private Long idEspecialidad;

    @Column(name = "especialidad", length = 100, nullable = false)
    private String especialidad;

    @OneToMany(mappedBy = "especialidad")
    private List<ProfesorEspecialidad> profesorEspecialidades;

    @OneToMany(mappedBy = "especialidad")
    private List<Curso> cursos;
}