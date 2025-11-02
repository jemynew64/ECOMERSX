package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Table(name = "detalles_pedido", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_pedido", "id_producto"}) // Restricción UNIQUE de la BD
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalle;

    // **NOTA IMPORTANTE:**
    // En el SQL original, id_producto no tiene una FK a Productos.
    // Esto se maneja en la Entidad con este campo simple.
    private Integer idProducto;
    private String nombreProductoSnapshot;
    private BigDecimal precioUnitario; // Usar BigDecimal para tipo NUMERIC
    private Integer cantidad;

    // Relación ManyToOne: Varios Detalles_Pedido pertenecen a un Pedido
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Pedido pedido;
}