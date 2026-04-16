package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idusuario")
    private Long idUsuario;

    @OneToOne
    @JoinColumn(name = "idpersona", referencedColumnName = "idpersona")
    private Persona persona;

    @Column(name = "username", length = 50, unique = true, nullable = false)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "estado", length = 20)
    private String estado;

    @Column(name = "fechacreacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "usuario")
    private List<UsuarioRol> usuarioRoles;

    @OneToMany(mappedBy = "usuario")
    private List<ProfesorEspecialidad> profesorEspecialidades;

    @OneToMany(mappedBy = "profesor")
    private List<Capacitacion> capacitacionesComoProfesor;

    @OneToMany(mappedBy = "administrador")
    private List<Capacitacion> capacitacionesComoAdmin;

    @OneToMany(mappedBy = "alumno")
    private List<Matricula> matriculasComoAlumno;

    @OneToMany(mappedBy = "administrador")
    private List<Matricula> matriculasComoAdmin;
}