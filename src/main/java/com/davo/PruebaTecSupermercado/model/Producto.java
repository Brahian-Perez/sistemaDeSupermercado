package com.davo.PruebaTecSupermercado.model;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "NOMBRE", nullable = false, unique = false)
    private String nombre;
    @Column (name = "CATEGORIA", nullable = false, unique = false)
    private String categoria;
    @Column (name = "PRECIO", nullable = false, unique = false)
    private Double precio;
    @Column (name = "CANTIDAD", nullable = false, unique = false)
    private Integer cantidad;



}
