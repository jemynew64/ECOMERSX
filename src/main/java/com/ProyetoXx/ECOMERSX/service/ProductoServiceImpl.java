package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.domain.Categoria;
import com.ProyetoXx.ECOMERSX.domain.Producto;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Producto.ProductoResponseDTO;
import com.ProyetoXx.ECOMERSX.exception.ResourceNotFoundException;
import com.ProyetoXx.ECOMERSX.repository.CategoriaRepository;
import com.ProyetoXx.ECOMERSX.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements ProductoService {

    // INYECCIÓN POR CONSTRUCTOR (en lugar de @Autowired)
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    //  Constructor: Spring inyecta automáticamente las dependencias aquí
    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<ProductoResponseDTO> obtenerTodos() {
        List<Producto> productos = productoRepository.findAll();
        return productos.stream()
                .map(this::convertirADTORespuesta)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO) {
        Producto producto = new Producto();
        producto.setNombre(productoRequestDTO.getNombre());
        producto.setDescripcion(productoRequestDTO.getDescripcion());
        producto.setPrecio(productoRequestDTO.getPrecio());
        producto.setStock(productoRequestDTO.getStock());

        if (productoRequestDTO.getIdCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(productoRequestDTO.getIdCategoria())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
            producto.setCategoria(categoria);
        }

        Producto productoGuardado = productoRepository.save(producto);
        return convertirADTORespuesta(productoGuardado);
    }

    @Override
    public void eliminarProducto(Integer idProducto) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no existente."));
        productoRepository.delete(producto);
    }

    @Override
    public ProductoResponseDTO obtenerProductoPorId(Integer idProducto) {
        Producto productoEncontrado = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + idProducto + " no encontrado."));
        return convertirADTORespuesta(productoEncontrado);
    }

    @Override
    public ProductoResponseDTO actualizarProducto(Producto producto) {
        Producto productoAntiguo = productoRepository.findById(producto.getIdProducto())
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        productoAntiguo.setNombre(producto.getNombre());
        productoAntiguo.setPrecio(producto.getPrecio());
        productoAntiguo.setStock(producto.getStock());
        productoAntiguo.setDescripcion(producto.getDescripcion());

        /* aca lo que hice fue llamar a
         Todoo el objeto con el ID porque al parecer de la otra forma
         no tiene el contexto del nombre para ponerle y que salga a la
         hora response*/
        Categoria categoria = categoriaRepository.findById(producto.getCategoria().getIdCategoria())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        productoAntiguo.setCategoria(categoria);

        productoRepository.save(productoAntiguo);
        return convertirADTORespuesta(productoAntiguo);
    }

    private ProductoResponseDTO convertirADTORespuesta(Producto producto) {
        ProductoResponseDTO response = new ProductoResponseDTO();
        response.setIdProducto(producto.getIdProducto());
        response.setNombre(producto.getNombre());
        response.setPrecio(producto.getPrecio());

        if (producto.getCategoria() != null) {
            response.setNombreCategoria(producto.getCategoria().getNombre());
        }

        return response;
    }
}
