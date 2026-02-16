package com.davo.PruebaTecSupermercado.mapper;


import com.davo.PruebaTecSupermercado.dto.ProductoDTO;
import com.davo.PruebaTecSupermercado.dto.SucursalDTO;
import com.davo.PruebaTecSupermercado.model.Producto;

public class Mapper {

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
}