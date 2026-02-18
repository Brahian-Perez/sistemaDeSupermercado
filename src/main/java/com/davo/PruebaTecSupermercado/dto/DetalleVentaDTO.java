package com.davo.PruebaTecSupermercado.dto;

import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDTO {
    private Long id;
    private Long idProducto;
    private String nombreProducto;
    private String categoria;
    private Integer cantProducto;
    private Double precio;
    private Double subtotal;
}