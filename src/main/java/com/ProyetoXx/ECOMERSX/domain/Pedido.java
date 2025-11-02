package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "pedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;

    private LocalDateTime fechaPedido;
    private BigDecimal total; // Usar BigDecimal para tipo NUMERIC
    private String estado;

    // Relación ManyToOne: Varios Pedidos pertenecen a un Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Cliente cliente;

    // Relación ManyToOne: Varios Pedidos usan una Dirección (puede ser NULL)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_direccion_envio")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Direccion direccionEnvio;

    // Relación OneToMany: Un Pedido tiene varios Detalles_Pedido
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<DetallePedido> detalles;
}