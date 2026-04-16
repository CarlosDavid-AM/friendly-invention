package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "metodospago")
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmetodo")
    private Long idMetodo;

    @Column(name = "metodopago", length = 50, nullable = false)
    private String metodoPago;

    @OneToMany(mappedBy = "metodoPago")
    private List<Pago> pagos;
}