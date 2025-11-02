package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.domain.Cliente;
import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteResponseDTO;
import com.ProyetoXx.ECOMERSX.exception.ResourceNotFoundException;
import com.ProyetoXx.ECOMERSX.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<ClienteResponseDTO> obtenerTodos() {
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    @Override
    public ClienteResponseDTO crearCliente(ClienteRequestDTO request) {
        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        // Aquí en un flujo real deberías hashear la contraseña y guardarla en passwordHash
        cliente.setPasswordHash(request.getPassword());
        cliente.setTelefono(request.getTelefono());
        cliente.setFechaRegistro(LocalDateTime.now());

        Cliente guardado = clienteRepository.save(cliente);
        return toResponseDTO(guardado);
    }

    @Override
    public ClienteResponseDTO obtenerPorId(Integer idCliente) {
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        return toResponseDTO(cliente);
    }

    @Override
    public ClienteResponseDTO actualizarCliente(Integer idCliente, ClienteRequestDTO request) {
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        if (request.getPassword() != null) {
            // De nuevo, en producción deberías hashear
            cliente.setPasswordHash(request.getPassword());
        }
        cliente.setTelefono(request.getTelefono());

        Cliente actualizado = clienteRepository.save(cliente);
        return toResponseDTO(actualizado);
    }

    @Override
    public void eliminarCliente(Integer idCliente) {
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        clienteRepository.delete(cliente);
    }

    private ClienteResponseDTO toResponseDTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setIdCliente(cliente.getIdCliente());
        dto.setNombre(cliente.getNombre());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        dto.setFechaRegistro(cliente.getFechaRegistro());
        return dto;
    }
}

