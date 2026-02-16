package com.davo.PruebaTecSupermercado.repository;

import com.davo.PruebaTecSupermercado.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepocitory extends JpaRepository <Producto, Long> {
}
