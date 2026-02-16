package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.ProductoDTO;

import com.davo.PruebaTecSupermercado.repository.ProductoRepocitory;
import org.springframework.beans.factory.annotation.Autowired;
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
        return null;
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productodto) {
        return null;
    }

    @Override
    public void eliminarProducto(Long id) {

    }
}
