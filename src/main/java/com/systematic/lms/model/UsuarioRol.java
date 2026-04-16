package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarioroles")
public class UsuarioRol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idusuariorol")
    private Long idUsuarioRol;

    @ManyToOne
    @JoinColumn(name = "idrol", referencedColumnName = "idrol", nullable = false)
    private Rol rol;

    @ManyToOne
    @JoinColumn(name = "idusuario", referencedColumnName = "idusuario", nullable = false)
    private Usuario usuario;
}