package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "carrito")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Carrito {
    // La clave primaria es también la clave foránea a Cliente
    @Id
    @Column(name = "id_cliente")
    private Integer idCliente;

    // Relación OneToOne: Un Carrito pertenece a un Cliente (FK es la PK)
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId // Indica que se usa la PK de esta entidad como la FK
    @JoinColumn(name = "id_cliente")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Cliente cliente;

    // Relación OneToMany: Un Carrito tiene varios Items_Carrito
    @OneToMany(mappedBy = "carrito", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<ItemCarrito> items;
}