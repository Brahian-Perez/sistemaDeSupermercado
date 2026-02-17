package com.davo.PruebaTecSupermercado.repository;

import com.davo.PruebaTecSupermercado.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepocitory extends JpaRepository <Producto, Long> {
    //buscar producto por nombe
    Optional <Producto> findByNombre(String nombre);

}
