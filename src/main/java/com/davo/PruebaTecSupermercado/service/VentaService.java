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
        if (ventaDto == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDto.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        // Buscar sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        // Crear venta
        Venta venta = new Venta();
        venta.setFecha(ventaDto.getFecha());
        venta.setEstado(ventaDto.getEstado());
        venta.setSucursal(suc);

        List<DetalleVenta> detalles = new ArrayList<>();
        double total = 0;

        // Procesar cada detalle
        for (DetalleVentaDTO detDTO : ventaDto.getDetalle()) {
            Producto producto = productoRepo.findById(detDTO.getIdProducto())
                    .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

            if (producto.getCantidad() < detDTO.getCantProducto()) {
                throw new RuntimeException("Stock insuficiente de: " + producto.getNombre());
            }

            // Descontar stock
            producto.setCantidad(producto.getCantidad() - detDTO.getCantProducto());
            productoRepo.save(producto);

            // Crear detalle de venta
            DetalleVenta detalle = new DetalleVenta();
            detalle.setProducto(producto);
            detalle.setCantProducto(detDTO.getCantProducto());
            detalle.setPrecio(detDTO.getPrecio());
            detalle.setVenta(venta);

            detalles.add(detalle);

            total += detDTO.getPrecio() * detDTO.getCantProducto();
        }

        venta.setDetalle(detalles);
        venta.setTotal(total);

        venta = ventaRepo.save(venta);

        return Mapper.toDTO(venta);
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDto) {
        Venta venta = ventaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        if (ventaDto.getFecha() != null) venta.setFecha(ventaDto.getFecha());
        if (ventaDto.getEstado() != null) venta.setEstado(ventaDto.getEstado());
        if (ventaDto.getTotal() != null) venta.setTotal(ventaDto.getTotal());

        if (ventaDto.getIdSucursal() != null) {
            Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal())
                    .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
            venta.setSucursal(suc);
        }

        venta = ventaRepo.save(venta);
        return Mapper.toDTO(venta);
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta venta = ventaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        ventaRepo.delete(venta);
    }
}
