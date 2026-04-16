package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpago")
    private Long idPago;

    @ManyToOne
    @JoinColumn(name = "idmatricula", referencedColumnName = "idmatricula", nullable = false)
    private Matricula matricula;

    @ManyToOne
    @JoinColumn(name = "idmetodo", referencedColumnName = "idmetodo", nullable = false)
    private MetodoPago metodoPago;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "amortizacion", precision = 10, scale = 2)
    private BigDecimal amortizacion;

    @Column(name = "monto", precision = 10, scale = 2)
    private BigDecimal monto;

    @Column(name = "estado", length = 20)
    private String estado;
}