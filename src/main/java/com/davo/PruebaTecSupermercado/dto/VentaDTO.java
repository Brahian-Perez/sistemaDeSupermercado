package com.davo.PruebaTecSupermercado.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDTO {
    private Long id;
    private LocalDate fecha;
    private String estado;

    // datos de sucursal
    private Long idSucursal;

    //lista de detalle
    private List<DetalleVentaDTO> detalle;

    //total de venta
    private Double total;
}
