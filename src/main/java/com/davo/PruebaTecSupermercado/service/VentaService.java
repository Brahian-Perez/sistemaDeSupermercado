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
        VentaDTO dto;
        for (Venta v : ventas) {
            dto = Mapper.toDTO(v);
            ventasDto.add(dto);

        }
        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        // Validaciones
        if (ventaDto == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDto.getIdSucursal() == null)
            throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir almenos un producto");

        //Buscar la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        if (suc == null) {
            throw new NotFoundException("Sucursal no encontrada");
        }
        //Crear la venta
        Venta vent = new Venta();
        vent.setFecha(ventaDto.getFecha());
        vent.setEstado(ventaDto.getEstado());
        vent.setSucursal(suc);
        vent.setTotal(ventaDto.getTotal());

        // La lista de detalles
        // --> Acá están los productos
        List<DetalleVenta> detalles = new ArrayList<>();

        for (DetalleVentaDTO detDTO : ventaDto.getDetalle()) {

            // Buscar producto por id (tu detDTO usa id como id de producto)

            Producto p = productoRepo.findByNombre(detDTO.getNombreProducto()).orElse(null);

            if (p == null) {

                    throw new RuntimeException("Producto no encontrado: " +detDTO.getNombreProducto());
                }

                // Crear detalle
                DetalleVenta detalleVent = new DetalleVenta();
                detalleVent.setPrecio(detDTO.getPrecio());
                detalleVent.setCantProducto(detDTO.getCantProducto());
                detalleVent.setVenta(vent);

                detalles.add(detalleVent);
            }

            //seteado el detalle de lista de venta
            vent.setDetalle(detalles);
            //guardar en la BD
            ventaRepo.save(vent);
            //Mapeo de salida
            VentaDTO ventaSalida = Mapper.toDTO(vent);
            return ventaSalida;
        }

        @Override
        public VentaDTO actualizarVenta (Long id, VentaDTO ventaDto){
            Venta v = ventaRepo.findById(id).orElse(null);
            if (v == null) throw new RuntimeException("Venta no encontrada");
            if (ventaDto.getFecha()!=null){
                v.setFecha(ventaDto.getFecha());
            }
            if (ventaDto.getEstado()!=null){
                v.setEstado(ventaDto.getEstado());
            }
            if (ventaDto.getTotal()!=null){
                v.setTotal(ventaDto.getTotal());
            }
            if (ventaDto.getIdSucursal()!=null){
                Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
                if (suc== null ) throw new NotFoundException("Sucursal no encontrada");
                v.setSucursal(suc);
            }
            ventaRepo.save(v);
            VentaDTO ventaSalida=Mapper.toDTO(v);
            return ventaSalida;
        }
        @Override
        public void eliminarVenta (Long id){
        Venta v=ventaRepo.findById(id).orElse(null);
        if (v==null)throw  new RuntimeException("Venta no encontrada");
        ventaRepo.delete(v);
        }
    }
