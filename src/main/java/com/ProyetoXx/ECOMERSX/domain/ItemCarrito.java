package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "items_carrito", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_cliente", "id_producto"}) // Restricción UNIQUE de la BD
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemCarrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idItem;

    private Integer cantidad;

    // Relación ManyToOne: Varios Items_Carrito pertenecen a un Carrito
    // El campo "id_cliente" es el FK en la BD, mapea a la entidad Carrito
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Carrito carrito;

    // Relación ManyToOne: Varios Items_Carrito contienen un Producto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Producto producto;
}