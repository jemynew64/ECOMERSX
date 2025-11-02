package com.ProyetoXx.ECOMERSX.controller;

import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteRequestDTO;
import com.ProyetoXx.ECOMERSX.dto.Cliente.ClienteResponseDTO;
import com.ProyetoXx.ECOMERSX.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<ClienteResponseDTO> obtenerTodos() {
        return clienteService.obtenerTodos();
    }

    @PostMapping
    public ClienteResponseDTO crearCliente(@RequestBody ClienteRequestDTO request) {
        return clienteService.crearCliente(request);
    }

    @GetMapping("/{idCliente}")
    public ClienteResponseDTO obtenerPorId(@PathVariable Integer idCliente) {
        return clienteService.obtenerPorId(idCliente);
    }

    @PutMapping("/{idCliente}")
    public ClienteResponseDTO actualizarCliente(@PathVariable Integer idCliente, @RequestBody ClienteRequestDTO request) {
        return clienteService.actualizarCliente(idCliente, request);
    }

    @DeleteMapping("/{idCliente}")
    public void eliminarCliente(@PathVariable Integer idCliente) {
        clienteService.eliminarCliente(idCliente);
    }
}

