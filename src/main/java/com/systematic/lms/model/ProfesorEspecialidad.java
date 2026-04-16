package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "profesoresespecialidades")
public class ProfesorEspecialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK surrogate si no tienes PK compuesta

    @ManyToOne
    @JoinColumn(name = "idusuario", referencedColumnName = "idusuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idespecialidad", referencedColumnName = "idespecialidad", nullable = false)
    private Especialidad especialidad;
}