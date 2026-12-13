package com.uisrael.demo.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Long idRol;

    @Enumerated(EnumType.STRING)
    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private RolNombre nombre;

    @Column(name = "descripcion", length = 200)
    private String descripcion;

    public enum RolNombre {
        ADMINISTRADOR,
        VENDEDOR,
        RESPONSABLE_FARMACIA,
        DISTRIBUCION
    }
}
