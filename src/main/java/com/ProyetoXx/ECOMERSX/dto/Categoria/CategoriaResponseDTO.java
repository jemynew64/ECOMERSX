package com.ProyetoXx.ECOMERSX.dto.Categoria;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaResponseDTO {

    // ID generado por la base de datos
    private Integer idCategoria;

    // Nombre de la categoría
    private String nombre;

    // Conteo opcional de productos en esta categoría (útil en listados)
    private Integer numeroProductos;
}

