package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "personas")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpersona")
    private Long idPersona;

    @Column(name = "apellidos", length = 100)
    private String apellidos;

    @Column(name = "nombres", length = 100)
    private String nombres;

    @Column(name = "tipodoc", length = 10)
    private String tipoDoc;

    @Column(name = "nrodoc", length = 20, unique = true)
    private String nroDoc;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "genero", length = 1)
    private String genero;

    @Column(name = "fechanac")
    private LocalDate fechaNac;

    @OneToOne(mappedBy = "persona")
    private Usuario usuario;
}