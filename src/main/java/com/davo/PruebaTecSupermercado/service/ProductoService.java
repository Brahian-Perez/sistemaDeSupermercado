package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.ProductoDTO;

import com.davo.PruebaTecSupermercado.exception.NotFoundException;
import com.davo.PruebaTecSupermercado.mapper.Mapper;
import com.davo.PruebaTecSupermercado.model.Producto;
import com.davo.PruebaTecSupermercado.repository.ProductoRepocitory;
import org.hibernate.annotations.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepocitory repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {
         Producto prod = Producto.builder()
                .id(productoDto.getId())
                .nombre(productoDto.getNombre())
                .categoria(productoDto.getCategoria())
                .precio(productoDto.getPrecio())
                .cantidad(productoDto.getCantidad())
                .build();
        return Mapper.toDTO(repo.save(prod));

    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {
      //primero buscar si si existe el producto
        Producto prod = repo.findById(id)
        .orElseThrow(() ->new NotFoundException("Producto no encontrado"));


        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(prod.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public static void eliminarProducto(Long id) {
        if (!repo.existsById(id)){
            throw  new NotFoundException("Producto no encontrado para eliminar");
        }
        repo.deleteById(id);


    }
}
