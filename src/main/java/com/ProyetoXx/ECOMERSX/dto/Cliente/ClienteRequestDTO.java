package com.ProyetoXx.ECOMERSX.dto.Cliente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequestDTO {

    // Nombre completo del cliente
    private String nombre;

    // Email único (campo `email` en la entidad)
    private String email;

    // Contraseña en texto (el servicio deberá hashearla antes de guardarla)
    private String password;

    // Teléfono de contacto
    private String telefono;
}

