package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.VentaDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IVentaService {
    List<VentaDTO>traerVentas();
    VentaDTO crearVenta(Long id, VentaDTO vetaDto);
    VentaDTO actualizarVenta (Long id, VentaDTO ventaDtl);
    void VentaDTO (Long id);
}
