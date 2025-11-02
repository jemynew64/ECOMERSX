package com.ProyetoXx.ECOMERSX.domain;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
//Marca la clase como una Entidad JPA.
@Entity
//para marcar deliberadamente como se llama la tabla en la base de datos
@Table(name = "categorias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {
    @Id
    //es como decir que el ID es autoincremental
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCategoria;

    @Column(unique = true)
    private String nombre;

    // Relación OneToMany: Una Categoría tiene muchos Productos
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Producto> productos;
}