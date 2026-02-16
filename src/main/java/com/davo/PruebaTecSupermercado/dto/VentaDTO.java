package com.davo.PruebaTecSupermercado.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class VentaDTO {
    private long Id;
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
