package com.ProyetoXx.ECOMERSX.controller;

import com.ProyetoXx.ECOMERSX.domain.Producto;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoResponseDTO;
import com.ProyetoXx.ECOMERSX.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")

public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<ProductoResponseDTO> obtenerTodos() {
        return productoService.obtenerTodos();
    }

    @PostMapping
    public ProductoResponseDTO crearProducto(@RequestBody ProductoRequestDTO producto) {
        return productoService.crearProducto(producto);
    }

    @GetMapping("/{idProducto}")
    public ProductoResponseDTO obtenerPorId(@PathVariable Integer idProducto) {
        return productoService.obtenerProductoPorId(idProducto);
    }

    @PutMapping("/{idProducto}")
    public ProductoResponseDTO actualizarProducto(
            @PathVariable Integer idProducto,
            @RequestBody Producto producto) {
        producto.setIdProducto(idProducto);
        return productoService.actualizarProducto(producto);
    }

    @DeleteMapping("/{idProducto}")
    public void eliminarProducto(@PathVariable Integer idProducto) {
        productoService.eliminarProducto(idProducto);
    }
}