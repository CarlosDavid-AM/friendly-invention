package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "contenidos")
public class Contenido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcontenido")
    private Long idContenido;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "titulo", length = 150)
    private String titulo;

    @Column(name = "tipo", length = 50)
    private String tipo;

    @Column(name = "orden")
    private Integer orden;

    @ManyToOne
    @JoinColumn(name = "idcapacitacion", referencedColumnName = "idcapacitacion", nullable = false)
    private Capacitacion capacitacion;

    @OneToMany(mappedBy = "contenido")
    private List<Progreso> progresos;
}