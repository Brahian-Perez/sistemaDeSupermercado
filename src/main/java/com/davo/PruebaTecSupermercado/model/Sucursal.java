package com.davo.PruebaTecSupermercado.model;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Sucursal {
    @Id
 @GeneratedValue (strategy = GenerationType.IDENTITY)

    private long id;
    private String nombre;
    private String direccion;



}
