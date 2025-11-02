package com.ProyetoXx.ECOMERSX.dto.Cliente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponseDTO {

    // ID del cliente
    private Integer idCliente;

    // Nombre
    private String nombre;

    // Email (no enviar password)
    private String email;

    // Teléfono
    private String telefono;

    // Fecha de registro
    private LocalDateTime fechaRegistro;
}

