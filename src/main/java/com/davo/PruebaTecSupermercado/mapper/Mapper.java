package com.davo.PruebaTecSupermercado.mapper;

import com.davo.PruebaTecSupermercado.dto.ProductoDTO;


public class Mapper {

    //mapeo de producto a producto DTO

    public static ProductoDTO toDTO(Producto p){
        if (p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .build();

    }

    //mapeo de venta a venta DTO

    //mapeo de sucursal a sucursal DTO

}
