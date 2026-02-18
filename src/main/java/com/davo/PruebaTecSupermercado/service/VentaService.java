package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.davo.PruebaTecSupermercado.dto.VentaDTO;
import com.davo.PruebaTecSupermercado.exception.NotFoundException;
import com.davo.PruebaTecSupermercado.mapper.Mapper;
import com.davo.PruebaTecSupermercado.model.DetalleVenta;
import com.davo.PruebaTecSupermercado.model.Producto;
import com.davo.PruebaTecSupermercado.model.Sucursal;
import com.davo.PruebaTecSupermercado.model.Venta;
import com.davo.PruebaTecSupermercado.repository.ProductoRepocitory;
import com.davo.PruebaTecSupermercado.repository.SucursalRepository;
import com.davo.PruebaTecSupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import javax.print.attribute.standard.MediaSize;
import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepo;

    @Autowired
    private ProductoRepocitory productoRepo;

    @Autowired
    private SucursalRepository sucursalRepo;

    @Override
    public List<VentaDTO> traerVentas() {

        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();

        for (Venta v : ventas) {
            ventasDto.add(Mapper.toDTO(v));
        }

        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {

        // 🔹 Validaciones básicas
        if (ventaDto == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDto.getIdSucursal() == null)
            throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        // 🔹 Buscar sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        // 🔹 Crear venta
        Venta vent = new Venta();
        vent.setFecha(ventaDto.getFecha());
        vent.setEstado(ventaDto.getEstado());
        vent.setSucursal(suc);

        List<DetalleVenta> detalles = new ArrayList<>();
        double total = 0;

        // 🔹 Procesar detalles
        for (DetalleVentaDTO detDTO : ventaDto.getDetalle()) {

            Producto p = productoRepo.findById(detDTO.getIdProducto())
                    .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

            // Validar stock
            if (p.getCantidad() < detDTO.getCantProducto()) {
                throw new RuntimeException("Stock insuficiente de: " + p.getNombre());
            }

            // Descontar inventario
            p.setCantidad(p.getCantidad() - detDTO.getCantProducto());
            productoRepo.save(p);

            // Crear detalle
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProducto(detDTO.getCantProducto());
            detalleVent.setProducto(p);
            detalleVent.setVenta(vent);

            total += detDTO.getPrecio() * detDTO.getCantProducto();

            detalles.add(detalleVent);
        }

        // 🔹 Asignar detalles y total
        vent.setDetalle(detalles);
        vent.setTotal(total);

        // 🔹 Guardar venta
        ventaRepo.save(vent);

        return Mapper.toDTO(vent);
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDto) {

        Venta v = ventaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        if (ventaDto.getFecha() != null) v.setFecha(ventaDto.getFecha());
        if (ventaDto.getEstado() != null) v.setEstado(ventaDto.getEstado());
        if (ventaDto.getTotal() != null) v.setTotal(ventaDto.getTotal());

        if (ventaDto.getIdSucursal() != null) {
            Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal())
                    .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
            v.setSucursal(suc);
        }

        ventaRepo.save(v);
        return Mapper.toDTO(v);
    }

    @Override
    public void eliminarVenta(Long id) {

        Venta v = ventaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        ventaRepo.delete(v);
    }
}
