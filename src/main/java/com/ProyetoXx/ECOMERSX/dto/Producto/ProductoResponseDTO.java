package com.ProyetoXx.ECOMERSX.dto.Producto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

    // ID generado por la DB
    private Integer idProducto;

    // Datos del Producto
    private String nombre;
    private BigDecimal precio;

    // En lugar de devolver el objeto Categoria completo, solo devolvemos el nombre
    private String nombreCategoria;
}