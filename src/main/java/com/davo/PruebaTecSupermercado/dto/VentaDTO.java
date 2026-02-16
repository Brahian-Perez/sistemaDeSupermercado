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
    private long id;
    private LocalDate fecha;
    private String estado;
    private Double total;

    // datos de sucursal
    private long idSucursal;

    //lista de detalle
    private List<DetalleVentaDTO> detalle;

    //total de venta
    private Double Total;
}
