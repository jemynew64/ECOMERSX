package com.ProyetoXx.ECOMERSX.service;

import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {
    List<ClienteResponseDTO> obtenerTodos();

    ClienteResponseDTO crearCliente(ClienteRequestDTO request);

    ClienteResponseDTO obtenerPorId(Integer idCliente);

    ClienteResponseDTO actualizarCliente(Integer idCliente, ClienteRequestDTO request);

    void eliminarCliente(Integer idCliente);
}

