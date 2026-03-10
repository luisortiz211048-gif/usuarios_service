package com.dev.customerservice.entity;

import jakarta.persistence.*; 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder; 

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder 
@Entity 
@Table(name = "persona") 
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class PersonaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    private String genero;

    private int edad;

    @Column(unique = true, nullable = false, length = 20)
    private String identificacion;

    private String direccion;

    private String telefono;
}
