package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.SucursalDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ISucursalService {
    List <SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursalDto);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto );
    void eliminarSucursal (Long id);
}
