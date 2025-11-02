package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.domain.Categoria;
import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Categoria.CategoriaResponseDTO;
import com.ProyetoXx.ECOMERSX.exception.ResourceNotFoundException;
import com.ProyetoXx.ECOMERSX.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaResponseDTO> obtenerTodas() {
        List<Categoria> categorias = categoriaRepository.findAll();
        return categorias.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    @Override
    public CategoriaResponseDTO crearCategoria(CategoriaRequestDTO request) {
        Categoria categoria = new Categoria();
        categoria.setNombre(request.getNombre());
        Categoria guardada = categoriaRepository.save(categoria);
        return toResponseDTO(guardada);
    }

    @Override
    public CategoriaResponseDTO obtenerPorId(Integer idCategoria) {
        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        return toResponseDTO(categoria);
    }

    @Override
    public CategoriaResponseDTO actualizarCategoria(Integer idCategoria, CategoriaRequestDTO request) {
        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        categoria.setNombre(request.getNombre());
        Categoria actualizada = categoriaRepository.save(categoria);
        return toResponseDTO(actualizada);
    }

    @Override
    public void eliminarCategoria(Integer idCategoria) {
        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        categoriaRepository.delete(categoria);
    }

    private CategoriaResponseDTO toResponseDTO(Categoria categoria) {
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setIdCategoria(categoria.getIdCategoria());
        dto.setNombre(categoria.getNombre());
        if (categoria.getProductos() != null) {
            dto.setNumeroProductos(categoria.getProductos().size());
        } else {
            dto.setNumeroProductos(0);
        }
        return dto;
    }
}

