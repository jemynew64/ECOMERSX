package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "direcciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDireccion;

    private String calle;
    private String ciudad;
    private String estado;
    private String codigoPostal;
    private String tipoDireccion;

    // Relación ManyToOne: Varias Direcciones pertenecen a un Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false) // Especifica la columna FK
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Cliente cliente;

    // Relación OneToMany (opcional, para saber qué pedidos usaron esta dirección)
    @OneToMany(mappedBy = "direccionEnvio")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Pedido> pedidosQueUsaronEstaDireccion;
}