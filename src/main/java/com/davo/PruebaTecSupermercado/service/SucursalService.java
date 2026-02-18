package com.davo.PruebaTecSupermercado.service;

import com.davo.PruebaTecSupermercado.dto.SucursalDTO;
import com.davo.PruebaTecSupermercado.exception.NotFoundException;
import com.davo.PruebaTecSupermercado.mapper.Mapper;
import com.davo.PruebaTecSupermercado.model.Sucursal;
import com.davo.PruebaTecSupermercado.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SucursalService implements ISucursalService {

    @Autowired
    private SucursalRepository repo;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return repo.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        Sucursal suc = Sucursal.builder()
                .nombre(sucursalDto.getNombre())
                .direccion(sucursalDto.getDireccion())
                .build();

        return Mapper.toDTO(repo.save(suc));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto) {
        Sucursal suc = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada para actualizar"));

        if (sucursalDto.getNombre() != null) {
            suc.setNombre(sucursalDto.getNombre());
        }

        if (sucursalDto.getDireccion() != null) {
            suc.setDireccion(sucursalDto.getDireccion());
        }

        return Mapper.toDTO(repo.save(suc));
    }

    @Override
    public void eliminarSucursal(Long id) {
        Sucursal suc = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada para eliminar"));

        repo.delete(suc);
    }
}
