package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.ProductoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IProductoService  {
    List<ProductoDTO> traerProductos();
    ProductoDTO crearProducto (ProductoDTO productoDto);
    List<ProductoDTO> crearProductos(List<ProductoDTO> productos);
    ProductoDTO actualizarProducto(Long id, ProductoDTO productodto);
    void eliminarProducto (Long id);

}
