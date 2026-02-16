package com.davo.PruebaTecSupermercado.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDTO {
    private long id;
    private String nombreProducto;
    private Integer cantProducto;
    private Double precio;
    private Double subtotal;

}
