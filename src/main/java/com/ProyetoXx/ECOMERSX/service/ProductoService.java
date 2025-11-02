package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.domain.Producto;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoResponseDTO;

import java.util.List;

public interface ProductoService {

    List<ProductoResponseDTO> obtenerTodos();

    ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO);

    void eliminarProducto(Integer idProducto);

    ProductoResponseDTO obtenerProductoPorId(Integer idProducto);

    ProductoResponseDTO actualizarProducto(Producto producto);
}
