package com.uisrael.demo.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "farmacias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farmacia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_farmacia")
    private Long idFarmacia;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "direccion", nullable = false, length = 250)
    private String direccion;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "correo", length = 100)
    private String correo;

    @Column(name = "activo")
    private Boolean activo = true;
}
