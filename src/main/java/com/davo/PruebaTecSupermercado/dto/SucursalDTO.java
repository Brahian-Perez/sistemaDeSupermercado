package com.davo.PruebaTecSupermercado.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SucursalDTO {
    private long id;
    private String nombre;
    private String direccion;
}
