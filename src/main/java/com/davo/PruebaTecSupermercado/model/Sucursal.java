package com.davo.PruebaTecSupermercado.model;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sucursal {
    @Id
 @GeneratedValue (strategy = GenerationType.IDENTITY)

    private long id;
    private String nombre;
    private String direccion;



}
