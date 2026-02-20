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

    // =========================
    // Producto -> ProductoDTO
    // =========================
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

    // =========================
    // Sucursal -> SucursalDTO
    // =========================
    public static SucursalDTO toDTO(Sucursal s) {
        if (s == null) return null;

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }

    // =========================
    // Venta -> VentaDTO
    // =========================
    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) return null;

        var detallesDTO = venta.getDetalle().stream()
                .map(det -> DetalleVentaDTO.builder()
                        .id(det.getId())
                        .idProducto(det.getProducto().getId())
                        .nombreProducto(det.getProducto().getNombre())
                        .categoria(det.getProducto().getCategoria())
                        .cantProducto(det.getCantProducto())
                        .precio(det.getPrecio())
                        .subtotal(det.getPrecio() * det.getCantProducto())
                        .build()
                )
                .toList();

        double total = detallesDTO.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .idSucursal(venta.getSucursal().getId())
                .detalle(detallesDTO)
                .total(total)
                .build();

    }
}