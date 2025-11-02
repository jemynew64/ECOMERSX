package com.ProyetoXx.ECOMERSX.controller;

import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaResponseDTO;
import com.ProyetoXx.ECOMERSX.service.CategoriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaResponseDTO> obtenerTodas() {
        return categoriaService.obtenerTodas();
    }

    @PostMapping
    public CategoriaResponseDTO crearCategoria(@RequestBody CategoriaRequestDTO request) {
        return categoriaService.crearCategoria(request);
    }

    @GetMapping("/{idCategoria}")
    public CategoriaResponseDTO obtenerPorId(@PathVariable Integer idCategoria) {
        return categoriaService.obtenerPorId(idCategoria);
    }

    @PutMapping("/{idCategoria}")
    public CategoriaResponseDTO actualizarCategoria(@PathVariable Integer idCategoria, @RequestBody CategoriaRequestDTO request) {
        return categoriaService.actualizarCategoria(idCategoria, request);
    }

    @DeleteMapping("/{idCategoria}")
    public void eliminarCategoria(@PathVariable Integer idCategoria) {
        categoriaService.eliminarCategoria(idCategoria);
    }
}

