package com.davo.PruebaTecSupermercado.mapper;


import com.davo.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.davo.PruebaTecSupermercado.dto.ProductoDTO;
import com.davo.PruebaTecSupermercado.dto.SucursalDTO;
import com.davo.PruebaTecSupermercado.dto.VentaDTO;
import com.davo.PruebaTecSupermercado.model.DetalleVenta;
import com.davo.PruebaTecSupermercado.model.Producto;
import com.davo.PruebaTecSupermercado.model.Sucursal;
import com.davo.PruebaTecSupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {
//Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p) {
        if (p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }
//Mapeo de Sucursal a SucursalDTO
public static SucursalDTO toDTO(Sucursal s) {
    if (s == null) return null;

    return SucursalDTO.builder()
            .id(s.getId())
            .nombre(s.getNombre())
            .direccion(s.getDireccion())
            .build();
}
//Mapeo de Venta a VentaDTO
    //tipo de dato VAR es para cuando no savemos que tipo de dato nos va a llegar
public static VentaDTO toDTO(Venta venta) {
    if (venta == null) return null;

    var detalle = venta.getDetalle().stream()
            .map((DetalleVenta det) ->
                    DetalleVentaDTO.builder()
                            .id(det.getId())
                            .nombreProducto(det.getNombreProducto().getNombre())
                            .cantProducto(det.getCantProducto())
                            .precio(det.getPrecio())
                            .subtotal(det.getPrecio() * det.getCantProducto())
                            .build()
            )
            .collect(Collectors.toList());

    var total = detalle.stream()
            .map(DetalleVentaDTO::getSubtotal)
            .reduce(0.0, Double::sum);

    return VentaDTO.builder()
            .id(venta.getId())
            .fecha(venta.getFecha())
            .idSucursal(venta.getSucursal().getId())
            .estado(venta.getEstado())
            .detalle(detalle)
            .total(total)
            .build();
}
}
