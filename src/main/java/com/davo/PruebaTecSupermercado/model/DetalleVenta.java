package com.davo.PruebaTecSupermercado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    // venta
    @ManyToOne
    private Venta venta;

    // producto
    @ManyToOne
    private Producto nombreProducto;
    private Integer cantProducto;
    private Double precio;

}
