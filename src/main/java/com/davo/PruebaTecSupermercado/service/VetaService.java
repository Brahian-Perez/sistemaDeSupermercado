package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.VentaDTO;

import java.util.List;

public class VetaService implements IVentaService{
    @Override
    public List<VentaDTO> traerVentas() {
        return List.of();
    }

    @Override
    public VentaDTO crearVenta(Long id, VentaDTO vetaDto) {
        return null;
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDtl) {
        return null;
    }

    @Override
    public void VentaDTO(Long id) {

    }
}
