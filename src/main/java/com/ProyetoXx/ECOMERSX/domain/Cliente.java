package com.ProyetoXx.ECOMERSX.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;

    private String nombre;

    @Column(unique = true)
    private String email;

    private String passwordHash;
    private String telefono;
    private LocalDateTime fechaRegistro;

    // Relación OneToMany: Un Cliente tiene varias Direcciones
    // MappedBy: Indica que el campo "cliente" en la clase Direccion es el dueño de la relación.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Direccion> direcciones;

    // Relación OneToMany: Un Cliente tiene varios Pedidos
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Pedido> pedidos;

    // Relación OneToOne para Carrito
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @PrimaryKeyJoinColumn // Indica que la PK de Carrito será la FK a Cliente
    private Carrito carrito;
}