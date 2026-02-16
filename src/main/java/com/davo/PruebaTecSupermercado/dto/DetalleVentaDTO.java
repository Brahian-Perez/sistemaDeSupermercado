package com.davo.PruebaTecSupermercado.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetalleVentaDTO {
    private long Id;
    private String nombreProducto;
    private Integer cantProducto;
    private Double precio;
    private Double subtotal;

}
