package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaResponseDTO;

import java.util.List;

public interface CategoriaService {

    List<CategoriaResponseDTO> obtenerTodas();

    CategoriaResponseDTO crearCategoria(CategoriaRequestDTO request);

    CategoriaResponseDTO obtenerPorId(Integer idCategoria);

    CategoriaResponseDTO actualizarCategoria(Integer idCategoria, CategoriaRequestDTO request);

    void eliminarCategoria(Integer idCategoria);
}

