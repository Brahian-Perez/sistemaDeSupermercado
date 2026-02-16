package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.SucursalDTO;

import java.util.List;

public class SucursalService implements ISucursalService{
    @Override
    public List<SucursalDTO> traerSucursales() {
        return List.of();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        return null;
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto) {
        return null;
    }

    @Override
    public void eliminarSucursal(Long id) {

    }
}
