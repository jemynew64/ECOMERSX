package com.ProyetoXx.ECOMERSX.dto.Producto;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDTO {

    // Datos necesarios para crear el Producto
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;

    // Clave Foránea: Solo se pide el ID de la Categoría
    private Integer idCategoria;
}